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
            boolean isInitialized = preferences.getBoolean("aero_proxy_init_v1", false);

            if (!isInitialized) {
                SharedPreferences.Editor editor = preferences.edit();
                editor.putString("proxy_ip", DEFAULT_HOST);
                editor.putInt("proxy_port", DEFAULT_PORT);
                editor.putString("proxy_secret", DEFAULT_SECRET);
                editor.putString("proxy_user", "");
                editor.putString("proxy_pass", "");
                editor.putBoolean("proxy_enabled", true);
                editor.putBoolean("proxy_enabled_calls", true);
                editor.putBoolean("aero_proxy_init_v1", true);
                editor.apply();

                SharedConfig.ProxyInfo info = new SharedConfig.ProxyInfo(
                        DEFAULT_HOST, DEFAULT_PORT, "", "", DEFAULT_SECRET
                );
                SharedConfig.addProxy(info);
                SharedConfig.currentProxy = info;
                SharedConfig.proxyEnabled = true;
                SharedConfig.saveProxyList();

                ConnectionsManager.setProxySettings(
                        true, DEFAULT_HOST, DEFAULT_PORT, "", "", DEFAULT_SECRET
                );
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }
}
