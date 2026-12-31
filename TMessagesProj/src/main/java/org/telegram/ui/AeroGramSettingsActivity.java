/*
 * This is the source code of Telegram for Android.
 * It is licensed under GNU GPL v. 2 or later.
 */

package org.telegram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.telegram.messenger.AeroGramConfig;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Cells.TextSettingsCell;
import org.telegram.ui.Components.LayoutHelper;

public class AeroGramSettingsActivity extends BaseFragment {

    private interface BooleanSetting {
        void set(boolean value);
    }

    public AeroGramSettingsActivity() {
        super();
    }

    @Override
    public View createView(Context context) {
        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setAllowOverlayTitle(true);
        actionBar.setTitle(getString(R.string.AeroGramSettings));
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        });
        actionBar.setAddToContainer(false);
        actionBar.setOccupyStatusBar(true);

        FrameLayout frame = new FrameLayout(context);
        frame.setBackgroundColor(getThemedColor(Theme.key_windowBackgroundGray));
        ScrollView scrollView = new ScrollView(context);
        scrollView.setClipToPadding(false);
        scrollView.setFillViewport(true);
        scrollView.setPadding(0, dp(12), 0, AndroidUtilities.navigationBarHeight + dp(20));
        frame.addView(scrollView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));

        LinearLayout content = new LinearLayout(context);
        content.setOrientation(LinearLayout.VERTICAL);
        scrollView.addView(content, new ScrollView.LayoutParams(ScrollView.LayoutParams.MATCH_PARENT, ScrollView.LayoutParams.WRAP_CONTENT));

        LinearLayout interfaceSection = addSection(content, R.string.AeroGramInterfaceSection);
        addToggle(interfaceSection, R.string.AeroGramIOSHeader, AeroGramConfig.isIOSHeaderEnabled(), AeroGramConfig::setIOSHeaderEnabled);
        addToggle(interfaceSection, R.string.AeroGramLiquidGlass, AeroGramConfig.isLiquidGlassEnabled(), AeroGramConfig::setLiquidGlassEnabled);
        addToggle(interfaceSection, R.string.AeroGramHidePhone, AeroGramConfig.isPhoneHidden(), AeroGramConfig::setPhoneHidden);
        addToggle(interfaceSection, R.string.AeroGramSquareAvatars, AeroGramConfig.areSquareAvatarsEnabled(), AeroGramConfig::setSquareAvatarsEnabled);
        addToggle(interfaceSection, R.string.AeroGramHideStories, AeroGramConfig.areStoriesHidden(), AeroGramConfig::setStoriesHidden);
        addToggle(interfaceSection, R.string.AeroGramShowSeconds, AeroGramConfig.areSecondsShown(), AeroGramConfig::setSecondsShown);

        LinearLayout chatSection = addSection(content, R.string.AeroGramChatsSection);
        addVideoShapeSelector(chatSection);
        addToggle(chatSection, R.string.AeroGramSimpleVideoAnimation, AeroGramConfig.isSimpleVideoAnimationEnabled(), AeroGramConfig::setSimpleVideoAnimationEnabled);
        addToggle(chatSection, R.string.AeroGramDisableAutoPlay, AeroGramConfig.isAutoPlayDisabled(), AeroGramConfig::setAutoPlayDisabled);
        addToggle(chatSection, R.string.AeroGramRearCamera, AeroGramConfig.isRearCameraDefault(), AeroGramConfig::setRearCameraDefault);
        addToggle(chatSection, R.string.AeroGramHDPhoto, AeroGramConfig.isHDPhotoDefault(), AeroGramConfig::setHDPhotoDefault);
        addToggle(chatSection, R.string.AeroGramJumpToFirst, AeroGramConfig.isJumpToFirstEnabled(), AeroGramConfig::setJumpToFirstEnabled);

        LinearLayout privacySection = addSection(content, R.string.AeroGramPrivacySection);
        addToggle(privacySection, R.string.AeroGramProfileIds, AeroGramConfig.areProfileIdsShown(), AeroGramConfig::setProfileIdsShown);
        addToggle(privacySection, R.string.AeroGramConfirmCalls, AeroGramConfig.isCallConfirmationEnabled(), AeroGramConfig::setCallConfirmationEnabled);
        addToggle(privacySection, R.string.AeroGramConfirmMedia, AeroGramConfig.isMediaConfirmationEnabled(), AeroGramConfig::setMediaConfirmationEnabled);

        return fragmentView = frame;
    }

    private LinearLayout addSection(LinearLayout content, int titleResId) {
        TextView title = new TextView(getContext());
        title.setText(titleResId);
        title.setTextColor(getThemedColor(Theme.key_windowBackgroundWhiteGrayText));
        title.setTextSize(13);
        title.setGravity(Gravity.CENTER_VERTICAL);
        title.setPadding(dp(32), 0, dp(16), dp(7));
        content.addView(title, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 16, 0, 0));

        LinearLayout card = new LinearLayout(getContext());
        card.setOrientation(LinearLayout.VERTICAL);
        GradientDrawable background = new GradientDrawable();
        background.setColor(getThemedColor(Theme.key_windowBackgroundWhite));
        background.setCornerRadius(dp(12));
        card.setBackground(background);
        content.addView(card, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 16, 0, 16, 10));
        return card;
    }

    private void addToggle(LinearLayout card, int titleResId, boolean initialValue, BooleanSetting setting) {
        TextCheckCell row = new TextCheckCell(getContext());
        row.setTextAndCheck(getString(titleResId), initialValue, false);
        row.setOnClickListener(v -> row.setChecked(!row.isChecked()));
        row.getCheckBox().setOnCheckedChangeListener((button, checked) -> setting.set(checked));
        card.addView(row, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
    }

    private void addVideoShapeSelector(LinearLayout card) {
        TextSettingsCell row = new TextSettingsCell(getContext());
        row.setTextAndValue(getString(R.string.AeroGramVideoShape), getVideoShapeName(AeroGramConfig.getVideoMessageShape()), false);
        row.setOnClickListener(v -> {
            if (getParentActivity() == null) {
                return;
            }
            CharSequence[] choices = {
                    getString(R.string.AeroGramVideoCircle),
                    getString(R.string.AeroGramVideoSquircle),
                    getString(R.string.AeroGramVideoHexagon)
            };
            new AlertDialog.Builder(getParentActivity())
                    .setTitle(R.string.AeroGramVideoShape)
                    .setItems(choices, (dialog, which) -> {
                        AeroGramConfig.setVideoMessageShape(which);
                        row.setTextAndValue(getString(R.string.AeroGramVideoShape), getVideoShapeName(which), false);
                    })
                    .show();
        });
        card.addView(row, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
    }

    private String getVideoShapeName(int shape) {
        if (shape == AeroGramConfig.VIDEO_SHAPE_SQUIRCLE) {
            return getString(R.string.AeroGramVideoSquircle);
        } else if (shape == AeroGramConfig.VIDEO_SHAPE_HEXAGON) {
            return getString(R.string.AeroGramVideoHexagon);
        }
        return getString(R.string.AeroGramVideoCircle);
    }
}
