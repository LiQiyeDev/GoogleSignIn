package com.botmaker.googlesignin.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.screens.Element;

/**
 * What the bot finds on Google's pages, by what every emulator's tree shows: the field Android states, and words.
 * Google's HTML ids reach the tree on some emulators only (MuMu 15, not LDPlayer 14), so none is a clue here.
 */
@SdkValue(SdkValue.Id.ELEMENTS)
public final class Elements {

    /** The page's text field: the address's, or a code's. */
    public static final Element FIELD = Element.textField();
    public static final Element PASSWORD = Element.passwordField();
    public static final Element FORGOT_EMAIL = Element.byText(Texts.FORGOT_EMAIL);
    public static final Element COULDNT_FIND = Element.byContaining(Texts.COULDNT_FIND);
    public static final Element VALID_EMAIL = Element.byContaining(Texts.VALID_EMAIL);
    public static final Element WRONG_PASSWORD = Element.byContaining(Texts.WRONG_PASSWORD);
    public static final Element ITS_YOU = Element.byContaining(Texts.ITS_YOU);
    public static final Element CODE = Element.byContaining(Texts.CODE);
    public static final Element BACKUP_CODES = Element.byContaining(Texts.BACKUP_CODES);
    /** What a code Google texted says of itself. */
    public static final Element TEXT_MESSAGE = Element.byContaining(Texts.TEXT_MESSAGE);
    public static final Element WRONG_CODE = Element.byContaining(Texts.WRONG_CODE);
    public static final Element CHECK_YOUR_PHONE = Element.byContaining(Texts.CHECK_YOUR_PHONE);
    public static final Element CHOOSE_HOW = Element.byContaining(Texts.CHOOSE_HOW);
    public static final Element ANOTHER_WAY_LIST = Element.byContaining(Texts.ANOTHER_WAY_LIST);
    public static final Element PASSKEY = Element.byContaining(Texts.PASSKEY);
    public static final Element TRY_ANOTHER_WAY = Element.byText(Texts.TRY_ANOTHER_WAY);
    /** The list of ways' row for the password, offered first when the account also has a passkey. */
    public static final Element PASSWORD_ROW = Element.byText(Texts.ENTER_PASSWORD);
    public static final Element PASSKEY_SCREEN_LOCK = Element.byContaining(Texts.PASSKEY_SCREEN_LOCK);
    /** The screen above a bottom sheet: a tap there closes the sheet. */
    public static final Element ABOVE_SHEET = Element.byId("touch_outside");
    public static final Element CAPTCHA = Element.byContaining(Texts.CAPTCHA);
    public static final Element REFUSED = Element.byContaining(Texts.REFUSED);
    public static final Element I_AGREE = Element.byText(Texts.I_AGREE);
    public static final Element GOOGLE_SERVICES = Element.byContaining(Texts.GOOGLE_SERVICES);
    public static final Element MORE = Element.byText(Texts.MORE);
    public static final Element ACCEPT = Element.byText(Texts.ACCEPT);
    public static final Element PHONE_NUMBER = Element.byContaining(Texts.PHONE_NUMBER);
    public static final Element SKIP = Element.byText(Texts.SKIP);
    public static final Element NOT_NOW = Element.byText(Texts.NOT_NOW);
    /** A row of the list of ways, each the tappable row around its words. */
    public static final Element PHONE_ROW = Element.byContaining(Texts.TAP_YES);
    public static final Element AUTHENTICATOR_ROW = Element.byContaining(Texts.AUTHENTICATOR);
    /** The first code's row: a texted code's, or the authenticator's when no other is offered. */
    public static final Element CODE_ROW = Element.byContaining(Texts.VERIFICATION_CODE).index(0);
    public static final Element FORGOT_EMAIL_2 = Element.byText(Texts.FORGOT_EMAIL_2)
            .shot("elements/forgot_email_2.png");
    public static final Element NEXT = Element.byText(Texts.NEXT).shot("elements/next.png");
    public static final Element PRIVATE_DNS = Element.byHolding(Texts.PRIVATE_DNS).shot("elements/private_dns.png");
    public static final Element PASSWORDS_ACCOUNTS = Element.byHolding(Texts.PASSWORDS_ACCOUNTS)
            .shot("elements/passwords_accounts.png");
    public static final Element SEARCH_ACTION_BAR_TWO_PANE = Element.byId("search_action_bar_two_pane");
    public static final Element LAYOUT_RESULTS = Element.byId("layout_results");
    public static final Element NAVIGATE_UP = Element.byLabel(Texts.NAVIGATE_UP);
    public static final Element SEARCH_SRC_TEXT = Element.byId("search_src_text");
    public static final Element MORE_OPTIONS = Element.byLabel(Texts.MORE_OPTIONS);
    public static final Element NETWORK_INTERNET = Element.byHolding(Texts.NETWORK_INTERNET);
    public static final Element CONNECTED_DEVICES = Element.byHolding(Texts.CONNECTED_DEVICES);
    public static final Element APPS = Element.byHolding(Texts.APPS);
    public static final Element NOTIFICATIONS = Element.byHolding(Texts.NOTIFICATIONS);
    public static final Element BATTERY = Element.byHolding(Texts.BATTERY);
    public static final Element STORAGE = Element.byHolding(Texts.STORAGE);
    public static final Element SOUND_VIBRATION = Element.byHolding(Texts.SOUND_VIBRATION);
    public static final Element DISPLAY = Element.byHolding(Texts.DISPLAY);
    public static final Element WALLPAPER_STYLE = Element.byHolding(Texts.WALLPAPER_STYLE);
    public static final Element ACCESSIBILITY = Element.byHolding(Texts.ACCESSIBILITY);
    public static final Element SECURITY = Element.byHolding(Texts.SECURITY);
    public static final Element PRIVACY = Element.byHolding(Texts.PRIVACY);
    public static final Element LOCATION = Element.byHolding(Texts.LOCATION);
    public static final Element SAFETY_EMERGENCY = Element.byHolding(Texts.SAFETY_EMERGENCY);
    public static final Element GOOGLE = Element.byHolding(Texts.GOOGLE);
    public static final Element SYSTEM = Element.byHolding(Texts.SYSTEM);
    public static final Element ABOUT_PHONE = Element.byHolding(Texts.ABOUT_PHONE);
    public static final Element INTERNET = Element.byHolding(Texts.INTERNET);
    public static final Element AIRPLANE_MODE = Element.byHolding(Texts.AIRPLANE_MODE);
    public static final Element HOTSPOT_TETHERING = Element.byHolding(Texts.HOTSPOT_TETHERING);
    public static final Element VPN = Element.byHolding(Texts.VPN);
    public static final Element PAIR_NEW_DEVICE = Element.byHolding(Texts.PAIR_NEW_DEVICE);
    public static final Element SEE_ALL = Element.byHolding(Texts.SEE_ALL);
    public static final Element CONNECTION_PREFERENCES = Element.byHolding(Texts.CONNECTION_PREFERENCES);
    public static final Element BITWARDEN = Element.byHolding(Texts.BITWARDEN);
    public static final Element SEE_ALL_29_APPS = Element.byHolding(Texts.SEE_ALL_29_APPS);
    public static final Element DEFAULT_APPS = Element.byHolding(Texts.DEFAULT_APPS);
    public static final Element UNUSED_APPS = Element.byHolding(Texts.UNUSED_APPS);
    public static final Element SPECIAL_APP_ACCESS = Element.byHolding(Texts.SPECIAL_APP_ACCESS);
    public static final Element GOOGLE_2 = Element.byHolding(Texts.GOOGLE).index(0);
    public static final Element GOOGLE_3 = Element.byHolding(Texts.GOOGLE).index(1);
    public static final Element ADD_ACCOUNT = Element.byHolding(Texts.ADD_ACCOUNT);
    public static final Element AUTOMATICALLY_SYNC_APP_DATA = Element.byHolding(Texts.AUTOMATICALLY_SYNC_APP_DATA);
    public static final Element CLEAR_HISTORY = Element.byHolding(Texts.CLEAR_HISTORY);
    public static final Element LEARNMORE = Element.byId("learnMore");
    public static final Element IDENTIFIERID = Element.byId("identifierId");
    public static final Element CREATE_ACCOUNT = Element.byText(Texts.CREATE_ACCOUNT);
    public static final Element CLOSE = Element.byText(Texts.CLOSE);
    public static final Element CANCEL_OR_USE_ANOTHER_DEVICE_BUT = Element.byId("cancel_or_use_another_device_button");
    public static final Element CONTINUE_BUTTON = Element.byId("continue_button");
    public static final Element CONTINUE = Element.byText(Texts.CONTINUE);
    public static final Element USE_YOUR_PASSKEY = Element.byLabel(Texts.USE_YOUR_PASSKEY);
    public static final Element ENTER_YOUR_PASSWORD = Element.byLabel(Texts.ENTER_PASSWORD);
    public static final Element TRY_ANOTHER_WAY_2 = Element.byLabel(Texts.TRY_ANOTHER_WAY);
    public static final Element YOUR_DEVICE_WORKS_BETTER_WITH_A = Element.byText(Texts.YOUR_DEVICE_WORKS_BETTER_WITH_A)
            .shot("elements/your_device_works_better_with_a.png");
    public static final Element YOUR_DEVICE_WILL_ASK_FOR_YOUR_FI = Element
            .byText(Texts.YOUR_DEVICE_WILL_ASK_FOR_YOUR_FI).shot("elements/your_device_will_ask_for_your_fi.png");
    public static final Element CHOOSE_HOW_YOU_WANT_TO_SIGN_IN = Element.byText(Texts.CHOOSE_HOW_YOU_WANT_TO_SIGN_IN)
            .shot("elements/choose_how_you_want_to_sign_in.png");
    public static final Element SELECTIONC7 = Element.byId("selectionc7").shot("elements/selectionc7.png");
    public static final Element YOU_HAVE_2_STEP_VERIFICATION_TUR = Element
            .byText(Texts.YOU_HAVE_2_STEP_VERIFICATION_TUR).shot("elements/you_have_2_step_verification_tur.png");
    public static final Element TAP_YES_ON_YOUR_PHONE_OR_TABLET = Element.byLabel(Texts.TAP_YES_ON_YOUR_PHONE_OR_TABLET)
            .shot("elements/tap_yes_on_your_phone_or_tablet.png");
    public static final Element GET_A_ONE_TIME_SECURITY_CODE_SIG = Element
            .byLabel(Texts.GET_A_ONE_TIME_SECURITY_CODE_SIG).shot("elements/get_a_one_time_security_code_sig.png");
    public static final Element CHECK_YOUR_DEVICE = Element.byContaining(Texts.CHECK_YOUR_GOOGLE_PIXEL_10).shot("elements/check_your_device.png");
    public static final Element GOOGLE_PLAY_TERMS_OF_SERVICE = Element.byText(Texts.GOOGLE_PLAY_TERMS_OF_SERVICE)
            .shot("elements/google_play_terms_of_service.png");
    public static final Element BACK_UP_DEVICE_DATA = Element.byId("sud_items_title").text(Texts.BACK_UP_DEVICE_DATA)
            .shot("elements/back_up_device_data.png");

    private Elements() {}
}
