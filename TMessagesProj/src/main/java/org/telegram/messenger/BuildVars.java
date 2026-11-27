package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

public class BuildVars {

    public static boolean DEBUG_VERSION = false;
    public static boolean LOGS_ENABLED = false;
    public static boolean DEBUG_PRIVATE_VERSION = false;
    public static boolean USE_CLOUD_STRINGS = true;
    public static boolean CHECK_UPDATES = false;
    public static boolean NO_SCOPED_STORAGE = Build.VERSION.SDK_INT <= 29;
    public static String BUILD_VERSION_STRING = "11.4.0";

    // ДАННЫЕ AEROGRAM:
    public static int APP_ID = 30678456;
    public static String APP_HASH = "f24a1ff7cbaba9ddb964a4022392608b";

    public static String SMS_HASH = "";
    public static String PLAYSTORE_APP_URL = "";
    public static String GOOGLE_API_KEY = "";
    public static String HUAWEI_APP_ID = "";

    private static Boolean betaApp;
    private static Boolean standaloneApp;

    static {
        if (ApplicationLoader.applicationContext != null) {
            SharedPreferences sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("systemConfig", Context.MODE_PRIVATE);
            LOGS_ENABLED = DEBUG_VERSION || sharedPreferences.getBoolean("logsEnabled", DEBUG_VERSION);
        }
    }

    public static boolean useInvoiceBilling() {
        return true;
    }

    private static boolean hasDirectCurrency() {
        return true;
    }

    public static boolean isStandaloneApp() {
        return true;
    }

    public static boolean isBetaApp() {
        return false;
    }

    public static boolean isHuaweiStoreApp() {
        return false;
    }

    public static String getSmsHash() {
        return SMS_HASH;
    }
}
