#!/bin/bash
set -e

echo "1. Вписываем ваши ключи APP_ID и APP_HASH..."
sed -i 's/public static int APP_ID = .*/public static int APP_ID = 30678456;/' TMessagesProj/src/main/java/org/telegram/messenger/BuildVars.java
sed -i 's/public static String APP_HASH = .*/public static String APP_HASH = "f24a1ff7cbaba9ddb964a4022392608b";/' TMessagesProj/src/main/java/org/telegram/messenger/BuildVars.java

echo "2. Меняем ID пакета на com.aerogram.messenger и название на AeroGram..."
sed -i 's/applicationId "org.telegram.messenger"/applicationId "com.aerogram.messenger"/g' TMessagesProj_App/build.gradle
sed -i 's/"Telegram"/"AeroGram"/g' TMessagesProj_App/build.gradle
sed -i 's/"Telegram Beta"/"AeroGram Beta"/g' TMessagesProj_App/build.gradle

echo "3. Создаем встроенный модуль MTProto + Fake-TLS..."
cat << 'JAVA' > TMessagesProj/src/main/java/org/telegram/messenger/AeroProxyManager.java
package org.telegram.messenger;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;

public class AeroProxyManager {
    private static final String DEFAULT_HOST = "mtproto.aerogram-node.net";
    private static final int DEFAULT_PORT = 443;
    private static final String DEFAULT_SECRET = "ee000000000000000000000000000001676f6f676c652e636f6d";

    public static void initAutoConnection() {
        try {
            SharedPreferences preferences = MessagesController.getGlobalMainSettings();
            if (!preferences.getBoolean("aero_proxy_init_v1", false)) {
                preferences.edit()
                    .putString("proxy_ip", DEFAULT_HOST)
                    .putInt("proxy_port", DEFAULT_PORT)
                    .putString("proxy_secret", DEFAULT_SECRET)
                    .putBoolean("proxy_enabled", true)
                    .putBoolean("proxy_enabled_calls", true)
                    .putBoolean("aero_proxy_init_v1", true)
                    .apply();

                SharedConfig.ProxyInfo info = new SharedConfig.ProxyInfo(DEFAULT_HOST, DEFAULT_PORT, "", "", DEFAULT_SECRET);
                SharedConfig.addProxy(info);
                SharedConfig.currentProxy = info;
                SharedConfig.proxyEnabled = true;
                SharedConfig.saveProxyList();

                ConnectionsManager.setProxySettings(true, DEFAULT_HOST, DEFAULT_PORT, "", "", DEFAULT_SECRET);
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }
}
JAVA

sed -i 's/SharedConfig.loadProxyList();/SharedConfig.loadProxyList();\n        AeroProxyManager.initAutoConnection();/' TMessagesProj/src/main/java/org/telegram/messenger/ApplicationLoader.java

echo "4. Настраиваем фирменную тему AMOLED Dark + Небесный электрик..."
mkdir -p TMessagesProj/src/main/res/values
cat << 'XML' > TMessagesProj/src/main/res/values/aerogram_theme.xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="aero_accent">#0088FF</color>
    <color name="aero_amoled_bg">#000000</color>
</resources>
XML

echo "5. Создаем файл облачной сборки APK..."
mkdir -p .github/workflows
cat << 'YML' > .github/workflows/build.yml
name: Build AeroGram APK
on:
  push:
  workflow_dispatch:

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - name: Checkout code
        uses: actions/checkout@v4
        with:
          submodules: recursive

      - name: Set up JDK 17
        uses: actions/setup-java@v4
        with:
          java-version: '17'
          distribution: 'temurin'

      - name: Setup Android SDK
        uses: android-actions/setup-android@v3

      - name: Grant execute permission
        run: chmod +x gradlew

      - name: Build AeroGram APK
        run: ./gradlew :TMessagesProj_App:assembleAfatDebug

      - name: Upload APK
        uses: actions/upload-artifact@v4
        with:
          name: AeroGram-APK
          path: TMessagesProj_App/build/outputs/apk/afat/debug/*.apk
YML

echo "6. Отправляем все изменения на GitHub..."
git add .
git commit -m "Build AeroGram"
git push
echo "=== ВСЁ ГОТОВО! Сборка запущена на GitHub ==="
