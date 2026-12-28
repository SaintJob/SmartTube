package com.liskovsoft.smartyoutubetv2.common.prefs;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * SMRTtube theme choice. The order of the arrays must match tools/gen_smrt_themes.py
 */
public class SmrtThemeData {
    public static final String[] THEMES = {"Material You", "Levendig", "Pastel", "Neon", "Glass"};
    public static final String[] COLORS = {"paars", "roze", "rood", "oranje", "geel", "groen", "turquoise", "blauw"};
    private static final String[] STYLE_KEYS = {"material", "levendig", "pastel", "neon", "glass"};
    public static final int THEME_MATERIAL = 0;
    public static final int THEME_GLASS = 4;
    private final SharedPreferences mPrefs;

    public SmrtThemeData(Context context) {
        mPrefs = context.getApplicationContext().getSharedPreferences("smrttube_theme", Context.MODE_PRIVATE);
    }

    public int getTheme() {
        return clamp(mPrefs.getInt("theme", THEME_GLASS), THEMES.length);
    }

    public void setTheme(int theme) {
        mPrefs.edit().putInt("theme", theme).commit();
    }

    public int getColor() {
        return clamp(mPrefs.getInt("color", 0), COLORS.length);
    }

    public void setColor(int color) {
        mPrefs.edit().putInt("color", color).commit();
    }

    public boolean isMaterialMulti() {
        return mPrefs.getBoolean("material_multi", false);
    }

    public void setMaterialMulti(boolean multi) {
        mPrefs.edit().putBoolean("material_multi", multi).commit();
    }

    public boolean isGlassOled() {
        return mPrefs.getBoolean("glass_oled", false);
    }

    public void setGlassOled(boolean oled) {
        mPrefs.edit().putBoolean("glass_oled", oled).commit();
    }

    /**
     * E.g. App.Theme.Smrt.glass.paars
     */
    public String getStylePrefix() {
        String key = STYLE_KEYS[getTheme()];

        if (getTheme() == THEME_MATERIAL && isMaterialMulti()) {
            key = "material3";
        } else if (getTheme() == THEME_GLASS && isGlassOled()) {
            key = "oled";
        }

        return "App.Theme.Smrt." + key + "." + COLORS[getColor()];
    }

    private static int clamp(int value, int size) {
        return value >= 0 && value < size ? value : 0;
    }
}
