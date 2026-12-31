/*
 * This is the source code of Telegram for Android.
 * It is licensed under GNU GPL v. 2 or later.
 */

package org.telegram.messenger;

import android.app.Activity;
import android.content.SharedPreferences;

public final class AeroGramConfig {
    public static final int VIDEO_SHAPE_CIRCLE = 0;
    public static final int VIDEO_SHAPE_SQUIRCLE = 1;
    public static final int VIDEO_SHAPE_HEXAGON = 2;

    private static final String PREFERENCES_NAME = "aerogram_config";

    private AeroGramConfig() {
    }

    private static SharedPreferences preferences() {
        return ApplicationLoader.applicationContext.getSharedPreferences(PREFERENCES_NAME, Activity.MODE_PRIVATE);
    }

    private static boolean getBoolean(String key, boolean defaultValue) {
        return preferences().getBoolean(key, defaultValue);
    }

    private static void putBoolean(String key, boolean value) {
        preferences().edit().putBoolean(key, value).apply();
    }

    public static boolean isIOSHeaderEnabled() {
        return getBoolean("ios_header", true);
    }

    public static void setIOSHeaderEnabled(boolean value) {
        putBoolean("ios_header", value);
    }

    public static boolean isLiquidGlassEnabled() {
        return getBoolean("liquid_glass", false);
    }

    public static void setLiquidGlassEnabled(boolean value) {
        putBoolean("liquid_glass", value);
    }

    public static boolean isPhoneHidden() {
        return getBoolean("hide_phone", false);
    }

    public static void setPhoneHidden(boolean value) {
        putBoolean("hide_phone", value);
    }

    public static boolean areSquareAvatarsEnabled() {
        return getBoolean("square_avatars", false);
    }

    public static void setSquareAvatarsEnabled(boolean value) {
        putBoolean("square_avatars", value);
    }

    public static boolean areStoriesHidden() {
        return getBoolean("hide_stories", false);
    }

    public static void setStoriesHidden(boolean value) {
        putBoolean("hide_stories", value);
    }

    public static boolean areSecondsShown() {
        return getBoolean("show_seconds", false);
    }

    public static void setSecondsShown(boolean value) {
        putBoolean("show_seconds", value);
    }

    public static int getVideoMessageShape() {
        int shape = preferences().getInt("video_message_shape", VIDEO_SHAPE_CIRCLE);
        return shape >= VIDEO_SHAPE_CIRCLE && shape <= VIDEO_SHAPE_HEXAGON ? shape : VIDEO_SHAPE_CIRCLE;
    }

    public static void setVideoMessageShape(int value) {
        int shape = value >= VIDEO_SHAPE_CIRCLE && value <= VIDEO_SHAPE_HEXAGON ? value : VIDEO_SHAPE_CIRCLE;
        preferences().edit().putInt("video_message_shape", shape).apply();
    }

    public static boolean isSimpleVideoAnimationEnabled() {
        return getBoolean("simple_video_animation", false);
    }

    public static void setSimpleVideoAnimationEnabled(boolean value) {
        putBoolean("simple_video_animation", value);
    }

    public static boolean isAutoPlayDisabled() {
        return getBoolean("disable_auto_play", false);
    }

    public static void setAutoPlayDisabled(boolean value) {
        putBoolean("disable_auto_play", value);
    }

    public static boolean isRearCameraDefault() {
        return getBoolean("rear_camera_default", false);
    }

    public static void setRearCameraDefault(boolean value) {
        putBoolean("rear_camera_default", value);
    }

    public static boolean isHDPhotoDefault() {
        return getBoolean("hd_photo_default", false);
    }

    public static void setHDPhotoDefault(boolean value) {
        putBoolean("hd_photo_default", value);
    }

    public static boolean isJumpToFirstEnabled() {
        return getBoolean("jump_to_first", false);
    }

    public static void setJumpToFirstEnabled(boolean value) {
        putBoolean("jump_to_first", value);
    }

    public static boolean areProfileIdsShown() {
        return getBoolean("show_profile_ids", false);
    }

    public static void setProfileIdsShown(boolean value) {
        putBoolean("show_profile_ids", value);
    }

    public static boolean isCallConfirmationEnabled() {
        return getBoolean("confirm_calls", false);
    }

    public static void setCallConfirmationEnabled(boolean value) {
        putBoolean("confirm_calls", value);
    }

    public static boolean isMediaConfirmationEnabled() {
        return getBoolean("confirm_media", false);
    }

    public static void setMediaConfirmationEnabled(boolean value) {
        putBoolean("confirm_media", value);
    }
}
