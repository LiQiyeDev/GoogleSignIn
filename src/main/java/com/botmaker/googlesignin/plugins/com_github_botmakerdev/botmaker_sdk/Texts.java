package com.botmaker.googlesignin.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.text.Words;

/**
 * The words of Google's sign-in pages, in English, one constant each. A button's are its whole text, whatever its case
 * ({@code Next} on the web page, {@code NEXT} on LDPlayer's native one); a sentence's are the part that tells it.
 */
@SdkValue(SdkValue.Id.TEXTS)
public final class Texts {

    public static final Words FORGOT_EMAIL = Words.of("Forgot email");
    public static final Words COULDNT_FIND = Words.of("couldn't find");
    public static final Words VALID_EMAIL = Words.of("enter a valid email");
    public static final Words WRONG_PASSWORD = Words.of("wrong password");
    public static final Words ITS_YOU = Words.of("it's you");
    public static final Words CODE = Words.of("code");
    public static final Words BACKUP_CODES = Words.of("8-digit backup code");
    public static final Words TEXT_MESSAGE = Words.of("text message");
    public static final Words WRONG_CODE = Words.of("wrong code");
    public static final Words CHECK_YOUR_PHONE = Words.of("check your phone");
    public static final Words CHOOSE_HOW = Words.of("choose how you want to sign in");
    public static final Words ANOTHER_WAY_LIST = Words.of("verify it's you another way");
    public static final Words PASSKEY = Words.of("use your passkey to");
    public static final Words TRY_ANOTHER_WAY = Words.of("Try another way");
    public static final Words ENTER_PASSWORD = Words.of("Enter your password");
    public static final Words PASSKEY_SCREEN_LOCK = Words.of("set up screen lock to use passkeys");
    public static final Words CAPTCHA = Words.of("type the text you hear or see");
    public static final Words REFUSED = Words.of("couldn't sign you in");
    public static final Words I_AGREE = Words.of("I agree");
    public static final Words GOOGLE_SERVICES = Words.of("google services");
    public static final Words MORE = Words.of("More");
    public static final Words ACCEPT = Words.of("Accept");
    public static final Words PHONE_NUMBER = Words.of("phone number");
    public static final Words SKIP = Words.of("Skip");
    public static final Words NOT_NOW = Words.of("Not now");
    public static final Words TAP_YES = Words.of("tap yes");
    public static final Words AUTHENTICATOR = Words.of("google authenticator");
    public static final Words VERIFICATION_CODE = Words.of("verification code");
    public static final Words FORGOT_EMAIL_2 = Words.of("Forgot email?");
    public static final Words NEXT = Words.of("Next");
    public static final Words PRIVATE_DNS = Words.of("Private DNS");
    public static final Words PASSWORDS_ACCOUNTS = Words.of("Passwords & accounts");
    public static final Words NAVIGATE_UP = Words.of("Navigate up");
    public static final Words MORE_OPTIONS = Words.of("More options");
    public static final Words NETWORK_INTERNET = Words.of("Network & internet");
    public static final Words CONNECTED_DEVICES = Words.of("Connected devices");
    public static final Words APPS = Words.of("Apps");
    public static final Words NOTIFICATIONS = Words.of("Notifications");
    public static final Words BATTERY = Words.of("Battery");
    public static final Words STORAGE = Words.of("Storage");
    public static final Words SOUND_VIBRATION = Words.of("Sound & vibration");
    public static final Words DISPLAY = Words.of("Display");
    public static final Words WALLPAPER_STYLE = Words.of("Wallpaper & style");
    public static final Words ACCESSIBILITY = Words.of("Accessibility");
    public static final Words SECURITY = Words.of("Security");
    public static final Words PRIVACY = Words.of("Privacy");
    public static final Words LOCATION = Words.of("Location");
    public static final Words SAFETY_EMERGENCY = Words.of("Safety & emergency");
    public static final Words GOOGLE = Words.of("Google");
    public static final Words SYSTEM = Words.of("System");
    public static final Words ABOUT_PHONE = Words.of("About phone");
    public static final Words INTERNET = Words.of("Internet");
    public static final Words AIRPLANE_MODE = Words.of("Airplane mode");
    public static final Words HOTSPOT_TETHERING = Words.of("Hotspot & tethering");
    public static final Words VPN = Words.of("VPN");
    public static final Words PAIR_NEW_DEVICE = Words.of("Pair new device");
    public static final Words SEE_ALL = Words.of("See all");
    public static final Words CONNECTION_PREFERENCES = Words.of("Connection preferences");
    public static final Words BITWARDEN = Words.of("Bitwarden");
    public static final Words SEE_ALL_29_APPS = Words.of("See all 29 apps");
    public static final Words DEFAULT_APPS = Words.of("Default apps");
    public static final Words UNUSED_APPS = Words.of("Unused apps");
    public static final Words SPECIAL_APP_ACCESS = Words.of("Special app access");
    public static final Words ADD_ACCOUNT = Words.of("Add account");
    public static final Words AUTOMATICALLY_SYNC_APP_DATA = Words.of("Automatically sync app data");
    public static final Words CLEAR_HISTORY = Words.of("Clear history");
    public static final Words CREATE_ACCOUNT = Words.of("Create account");
    public static final Words CLOSE = Words.of("Close");
    public static final Words CONTINUE = Words.of("Continue");
    public static final Words USE_YOUR_PASSKEY = Words.of("Use your passkey");
    public static final Words YOUR_DEVICE_WORKS_BETTER_WITH_A = Words
            .of("Your device works better with a Google Account:");
    public static final Words YOUR_DEVICE_WILL_ASK_FOR_YOUR_FI = Words
            .of("Your device will ask for your fingerprint, face, or screen lock");
    public static final Words CHOOSE_HOW_YOU_WANT_TO_SIGN_IN = Words.of("Choose how you want to sign in:");
    public static final Words YOU_HAVE_2_STEP_VERIFICATION_TUR = Words.of("You have 2-Step Verification turned on");
    public static final Words TAP_YES_ON_YOUR_PHONE_OR_TABLET = Words.of("Tap Yes on your phone or tablet");
    public static final Words GET_A_ONE_TIME_SECURITY_CODE_SIG = Words.of(
            "Get a one-time security code Sign in on another device with your passkey or security key to get a code");
    public static final Words GOOGLE_PLAY_TERMS_OF_SERVICE = Words.of("Google Play Terms of Service");
    public static final Words BACK_UP_DEVICE_DATA = Words.of("Back up device data");
    public static final Words CHECK_YOUR = Words.of("Check your");
    public static final Words TOO_MANY_FAILED_ATTEMPTS = Words.of("Too many failed attempts");
    public static final Words CHOOSE_AN_ACCOUNT_TO_GET_YOUR_CO = Words.of("Choose an account to get your code");

    private Texts() {}
}
