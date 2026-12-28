package com.liskovsoft.smartyoutubetv2.common.app.presenters.settings;

import android.content.Context;

import com.liskovsoft.smartyoutubetv2.common.app.models.playback.ui.OptionItem;
import com.liskovsoft.smartyoutubetv2.common.app.models.playback.ui.UiOptionItem;
import com.liskovsoft.smartyoutubetv2.common.app.presenters.AppDialogPresenter;
import com.liskovsoft.smartyoutubetv2.common.app.presenters.base.BasePresenter;
import com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData;
import com.liskovsoft.smartyoutubetv2.common.prefs.SmrtThemeData;
import com.liskovsoft.smartyoutubetv2.common.utils.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * Simple SMRTtube theme editor
 */
public class SmrtThemePresenter extends BasePresenter<Void> {
    private final SmrtThemeData mData;
    private final MainUIData mMainUIData;

    public SmrtThemePresenter(Context context) {
        super(context);
        mData = new SmrtThemeData(context);
        mMainUIData = MainUIData.instance(context);
    }

    public static SmrtThemePresenter instance(Context context) {
        return new SmrtThemePresenter(context);
    }

    public void show() {
        AppDialogPresenter dialog = AppDialogPresenter.instance(getContext());

        dialog.appendSingleButton(UiOptionItem.from("HERSTART en toepassen", option -> {
            mMainUIData.setColorScheme(mMainUIData.getSmrtColorScheme());
            Utils.restartTheApp(getContext());
        }));

        List<OptionItem> themes = new ArrayList<>();
        for (int i = 0; i < SmrtThemeData.THEMES.length; i++) {
            final int theme = i;
            themes.add(UiOptionItem.from(SmrtThemeData.THEMES[i], option -> {
                mData.setTheme(theme);
                useSmrtScheme();
            }, mData.getTheme() == i));
        }
        dialog.appendRadioCategory("Thema", themes);

        List<OptionItem> colors = new ArrayList<>();
        for (int i = 0; i < SmrtThemeData.COLORS.length; i++) {
            final int color = i;
            String name = SmrtThemeData.COLORS[i];
            colors.add(UiOptionItem.from(name.substring(0, 1).toUpperCase() + name.substring(1), option -> {
                mData.setColor(color);
                useSmrtScheme();
            }, mData.getColor() == i));
        }
        dialog.appendRadioCategory("Primaire kleur", colors);

        List<OptionItem> material = new ArrayList<>();
        material.add(UiOptionItem.from("1 primaire kleur", option -> {
            mData.setMaterialMulti(false);
            useSmrtScheme();
        }, !mData.isMaterialMulti()));
        material.add(UiOptionItem.from("Primair + 2 complementaire kleuren", option -> {
            mData.setMaterialMulti(true);
            useSmrtScheme();
        }, mData.isMaterialMulti()));
        dialog.appendRadioCategory("Material You: kleuren", material);

        List<OptionItem> glass = new ArrayList<>();
        glass.add(UiOptionItem.from("Kleurverloop", option -> {
            mData.setGlassOled(false);
            useSmrtScheme();
        }, !mData.isGlassOled()));
        glass.add(UiOptionItem.from("OLED: zwart + 1 kleur", option -> {
            mData.setGlassOled(true);
            useSmrtScheme();
        }, mData.isGlassOled()));
        dialog.appendRadioCategory("Glass: achtergrond", glass);

        dialog.showDialog("SMRTtube-thema");
    }

    private void useSmrtScheme() {
        mMainUIData.setColorScheme(mMainUIData.getSmrtColorScheme());
    }
}
