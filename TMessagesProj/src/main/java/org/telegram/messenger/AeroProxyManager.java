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
