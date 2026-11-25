package com.botmaker.googlesignin.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.googlesignin.Login;
import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.params.Params;
import com.botmaker.sdk.api.screens.Button;
import com.botmaker.sdk.api.screens.Do;
import com.botmaker.sdk.api.screens.Mark;
import com.botmaker.sdk.api.screens.Screen;
import com.botmaker.sdk.api.screens.Setup;
import com.botmaker.sdk.api.signin.NeedsYou;
import com.botmaker.sdk.api.signin.Refusal;
import com.botmaker.sdk.api.geometry.Point;

/**
 * Google's sign-in pages, one class and one constant each, told by what every look of the page shows: a field
 * Android states, and words, whatever their case. A message shown over a page (an address not found, a wrong
 * password) makes a page of its own, which the plain page is told apart from by that message's absence.
 *
 * <p>The map alone signs in: a page's {@code Do}s serve {@link Goals#SIGNED_IN}, the {@code first} preferred and the
 * {@code last} a last resort, and a field types a part of the dealt {@link Login} by its method, BotMaker typing the
 * secrets. A page only the user can answer is marked {@code needsYou}, one that ends the sign-in {@code refuses}.
 */
@SdkValue(SdkValue.Id.SCREEN_MAP)
public final class Screens {

    public static final class Home extends Screen {
        public final Mark privateDns = Mark.of(Elements.PRIVATE_DNS);
        public final Button searchActionBarTwoPane = Button.of(Elements.SEARCH_ACTION_BAR_TWO_PANE).tried().free();
        public final Button passwordsAndAccounts = Button.of(Pictures.PASSWORDS_AND_ACCOUNTS).free();
        public final Button networkInternet = Button.of(Elements.NETWORK_INTERNET).free();
        public final Button connectedDevices = Button.of(Elements.CONNECTED_DEVICES).free();
        public final Button apps = Button.of(Elements.APPS).free();
        public final Button notifications = Button.of(Elements.NOTIFICATIONS).free();
        public final Button battery = Button.of(Elements.BATTERY).free();
        public final Button storage = Button.of(Elements.STORAGE).free();
        public final Button soundVibration = Button.of(Elements.SOUND_VIBRATION).free();
        public final Button display = Button.of(Elements.DISPLAY).free();
        public final Button wallpaperStyle = Button.of(Elements.WALLPAPER_STYLE).free();
        public final Button accessibility = Button.of(Elements.ACCESSIBILITY).free();
        public final Button security = Button.of(Elements.SECURITY).free();
        public final Button privacy = Button.of(Elements.PRIVACY).free();
        public final Button location = Button.of(Elements.LOCATION).free();
        public final Button safetyEmergency = Button.of(Elements.SAFETY_EMERGENCY).free();
        public final Button passwordsAccounts = Button.of(Elements.PASSWORDS_ACCOUNTS).free();
        public final Button google = Button.of(Elements.GOOGLE).free();
        public final Button system = Button.of(Elements.SYSTEM).free();
        public final Button aboutPhone = Button.of(Elements.ABOUT_PHONE).free();
        public final Button internet = Button.of(Elements.INTERNET).free();
        public final Button airplaneMode = Button.of(Elements.AIRPLANE_MODE).free();
        public final Button hotspotTethering = Button.of(Elements.HOTSPOT_TETHERING).free();
        public final Button vpn = Button.of(Elements.VPN).free();
        public final Button privateDns2 = Button.of(Elements.PRIVATE_DNS).free();
        @Override
        public Setup setup() {
            return Setup
                    .named("Home")
                    .start()
                    .notes(
                            "searchActionBarTwoPane: Changes \"Navigate up\" shown; #search_src_text shown; \"More options\" shown; #search_action_bar_two_pane hidden")
                    .at(new Point(-266, -48))
                    .shot("screens/HOME.png");
        }
    }

    public static final Home HOME = new Home();

    public static final class Page extends Screen {
        public final Button navigateUp = Button.of(Elements.NAVIGATE_UP).free();
        public final Button searchSrcText = Button.of(Elements.SEARCH_SRC_TEXT).free();
        public final Button moreOptions = Button.of(Elements.MORE_OPTIONS).free();
        public final Mark layoutResults = Mark.of(Elements.LAYOUT_RESULTS);

        @Override
        public Setup setup() {
            return Setup.named("Page").at(new Point(208, 255)).shot("screens/PAGE.png").allCut();
        }
    }

    public static final Page PAGE = new Page();

    public static final class ConnectedDevices extends Screen {
        public final Mark connectedDevicesTitle = Mark.of(Pictures.CONNECTED_DEVICES_TITLE);
        public final Button pairNewDevice = Button.of(Elements.PAIR_NEW_DEVICE).free();
        public final Button seeAll = Button.of(Elements.SEE_ALL).free();
        public final Button connectionPreferences = Button.of(Elements.CONNECTION_PREFERENCES).free();
        public final Button searchActionBarTwoPane = Button.of(Elements.SEARCH_ACTION_BAR_TWO_PANE).free();
        public final Button networkInternet = Button.of(Elements.NETWORK_INTERNET).free();
        public final Button connectedDevices = Button.of(Elements.CONNECTED_DEVICES).free();
        public final Button apps = Button.of(Elements.APPS).free();
        public final Button notifications = Button.of(Elements.NOTIFICATIONS).free();
        public final Button battery = Button.of(Elements.BATTERY).free();
        public final Button storage = Button.of(Elements.STORAGE).free();
        public final Button soundVibration = Button.of(Elements.SOUND_VIBRATION).free();
        public final Button display = Button.of(Elements.DISPLAY).free();
        public final Button wallpaperStyle = Button.of(Elements.WALLPAPER_STYLE).free();
        public final Button accessibility = Button.of(Elements.ACCESSIBILITY).free();
        public final Button security = Button.of(Elements.SECURITY).free();
        public final Button privacy = Button.of(Elements.PRIVACY).free();
        public final Button location = Button.of(Elements.LOCATION).free();
        public final Button safetyEmergency = Button.of(Elements.SAFETY_EMERGENCY).free();
        public final Button passwordsAccounts = Button.of(Elements.PASSWORDS_ACCOUNTS).free();
        public final Button google = Button.of(Elements.GOOGLE).free();
        public final Button system = Button.of(Elements.SYSTEM).free();
        public final Button aboutPhone = Button.of(Elements.ABOUT_PHONE).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("CONNECTED_DEVICES")
                    .shot("screens/CONNECTED_DEVICES.png")
                    .from(Screens.HOME.connectedDevices);
        }
    }

    public static final ConnectedDevices CONNECTED_DEVICES = new ConnectedDevices();

    public static final class PairNewDevice extends Screen {
        public final Mark pairNewDeviceTitle = Mark.of(Pictures.PAIR_NEW_DEVICE_TITLE);
        public final Button navigateUp = Button.of(Elements.NAVIGATE_UP).free();
        public final Button searchActionBarTwoPane = Button.of(Elements.SEARCH_ACTION_BAR_TWO_PANE).free();
        public final Button networkInternet = Button.of(Elements.NETWORK_INTERNET).free();
        public final Button connectedDevices = Button.of(Elements.CONNECTED_DEVICES).free();
        public final Button apps = Button.of(Elements.APPS).free();
        public final Button notifications = Button.of(Elements.NOTIFICATIONS).free();
        public final Button battery = Button.of(Elements.BATTERY).free();
        public final Button storage = Button.of(Elements.STORAGE).free();
        public final Button soundVibration = Button.of(Elements.SOUND_VIBRATION).free();
        public final Button display = Button.of(Elements.DISPLAY).free();
        public final Button wallpaperStyle = Button.of(Elements.WALLPAPER_STYLE).free();
        public final Button accessibility = Button.of(Elements.ACCESSIBILITY).free();
        public final Button security = Button.of(Elements.SECURITY).free();
        public final Button privacy = Button.of(Elements.PRIVACY).free();
        public final Button location = Button.of(Elements.LOCATION).free();
        public final Button safetyEmergency = Button.of(Elements.SAFETY_EMERGENCY).free();
        public final Button passwordsAccounts = Button.of(Elements.PASSWORDS_ACCOUNTS).free();
        public final Button google = Button.of(Elements.GOOGLE).free();
        public final Button system = Button.of(Elements.SYSTEM).free();
        public final Button aboutPhone = Button.of(Elements.ABOUT_PHONE).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("PAIR_NEW_DEVICE")
                    .shot("screens/PAIR_NEW_DEVICE.png")
                    .from(Screens.CONNECTED_DEVICES.pairNewDevice);
        }
    }

    public static final PairNewDevice PAIR_NEW_DEVICE = new PairNewDevice();

    public static final class Apps extends Screen {
        public final Mark appsTitle = Mark.of(Pictures.APPS_TITLE);
        public final Button bitwarden = Button.of(Elements.BITWARDEN).free();
        public final Button seeAll29Apps = Button.of(Elements.SEE_ALL_29_APPS).free();
        public final Button defaultApps = Button.of(Elements.DEFAULT_APPS).free();
        public final Button unusedApps = Button.of(Elements.UNUSED_APPS).free();
        public final Button specialAppAccess = Button.of(Elements.SPECIAL_APP_ACCESS).free();
        public final Button searchActionBarTwoPane = Button.of(Elements.SEARCH_ACTION_BAR_TWO_PANE).free();
        public final Button networkInternet = Button.of(Elements.NETWORK_INTERNET).free();
        public final Button connectedDevices = Button.of(Elements.CONNECTED_DEVICES).free();
        public final Button apps = Button.of(Elements.APPS).free();
        public final Button notifications = Button.of(Elements.NOTIFICATIONS).free();
        public final Button battery = Button.of(Elements.BATTERY).free();
        public final Button storage = Button.of(Elements.STORAGE).free();
        public final Button soundVibration = Button.of(Elements.SOUND_VIBRATION).free();
        public final Button display = Button.of(Elements.DISPLAY).free();
        public final Button wallpaperStyle = Button.of(Elements.WALLPAPER_STYLE).free();
        public final Button accessibility = Button.of(Elements.ACCESSIBILITY).free();
        public final Button security = Button.of(Elements.SECURITY).free();
        public final Button privacy = Button.of(Elements.PRIVACY).free();
        public final Button location = Button.of(Elements.LOCATION).free();
        public final Button safetyEmergency = Button.of(Elements.SAFETY_EMERGENCY).free();
        public final Button passwordsAccounts = Button.of(Elements.PASSWORDS_ACCOUNTS).free();
        public final Button google = Button.of(Elements.GOOGLE).free();
        public final Button system = Button.of(Elements.SYSTEM).free();
        public final Button aboutPhone = Button.of(Elements.ABOUT_PHONE).free();

        @Override
        public Setup setup() {
            return Setup.named("APPS").shot("screens/APPS.png").from(Screens.PAIR_NEW_DEVICE.apps);
        }
    }

    public static final Apps APPS = new Apps();

    public static final class PasswordsAccounts extends Screen {
        public final Mark passwordsAccountsTitle = Mark.of(Pictures.PASSWORDS_ACCOUNTS_TITLE);
        public final Button searchActionBarTwoPane = Button.of(Elements.SEARCH_ACTION_BAR_TWO_PANE).free();
        public final Button networkInternet = Button.of(Elements.NETWORK_INTERNET).free();
        public final Button connectedDevices = Button.of(Elements.CONNECTED_DEVICES).free();
        public final Button apps = Button.of(Elements.APPS).free();
        public final Button notifications = Button.of(Elements.NOTIFICATIONS).free();
        public final Button battery = Button.of(Elements.BATTERY).free();
        public final Button storage = Button.of(Elements.STORAGE).free();
        public final Button soundVibration = Button.of(Elements.SOUND_VIBRATION).free();
        public final Button display = Button.of(Elements.DISPLAY).free();
        public final Button wallpaperStyle = Button.of(Elements.WALLPAPER_STYLE).free();
        public final Button accessibility = Button.of(Elements.ACCESSIBILITY).free();
        public final Button security = Button.of(Elements.SECURITY).free();
        public final Button privacy = Button.of(Elements.PRIVACY).free();
        public final Button location = Button.of(Elements.LOCATION).free();
        public final Button safetyEmergency = Button.of(Elements.SAFETY_EMERGENCY).free();
        public final Button passwordsAccounts = Button.of(Elements.PASSWORDS_ACCOUNTS).free();
        public final Button google = Button.of(Elements.GOOGLE_2).free();
        public final Button system = Button.of(Elements.SYSTEM).free();
        public final Button aboutPhone = Button.of(Elements.ABOUT_PHONE).free();
        public final Button google2 = Button.of(Elements.GOOGLE_3).free();
        public final Button bitwarden = Button.of(Elements.BITWARDEN).free();
        public final Button addAccount = Button.of(Elements.ADD_ACCOUNT).free();
        public final Button automaticallySyncAppData = Button.of(Elements.AUTOMATICALLY_SYNC_APP_DATA).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("PASSWORDS_ACCOUNTS")
                    .at(new Point(877, 738))
                    .shot("screens/PASSWORDS_ACCOUNTS.png")
                    .from(Screens.CONNECTED_DEVICES.passwordsAccounts);
        }
    }

    public static final PasswordsAccounts PASSWORDS_ACCOUNTS = new PasswordsAccounts();

    public static final class SearchPage extends Screen {
        public final Mark searchPageClearHistory = Mark.of(Pictures.SEARCH_PAGE_CLEAR_HISTORY);
        public final Button clearHistory = Button.of(Elements.CLEAR_HISTORY).free();

        @Override
        public Setup setup() {
            return Setup.named("SEARCH_PAGE").shot("screens/SEARCH_PAGE.png").from(Screens.PAGE.searchSrcText);
        }
    }

    public static final SearchPage SEARCH_PAGE = new SearchPage();

    public static final class Launcher extends Screen {
        public final Mark launcherBitwarden = Mark.of(Pictures.LAUNCHER_BITWARDEN);

        @Override
        public Setup setup() {
            return Setup.named("LAUNCHER").shot("screens/LAUNCHER.png").from(Screens.PAGE.navigateUp);
        }
    }

    public static final Launcher LAUNCHER = new Launcher();

    public static final class GoogleSignIn extends Screen {
        public final Mark googleSignInTitle = Mark.of(Pictures.GOOGLE_SIGN_IN_TITLE);
        public final Button learnmore = Button.of(Elements.LEARNMORE).tried().free();
        public final Button identifierid = Button.of(Elements.IDENTIFIERID).tried().free();
        public final Button forgotEmail = Button.of(Elements.FORGOT_EMAIL_2).free();
        public final Button next = Button.of(Elements.NEXT).free();
        public final Button createAccount = Button.of(Elements.CREATE_ACCOUNT).free();
        public final Button learnMoreClose = Button.of(Pictures.LEARN_MORE_CLOSE);

        @Override
        public Setup setup() {
            return Setup
                    .named("GOOGLE_SIGN_IN")
                    .notes("""
                            learnmore: Changes text "Close" shown; #learnMore hidden; #identifierId hidden; text "Forgot email?" hidden; text "Next" hidden; text "Create account" hidden
                            identifierid: Does nothing a visitor sees\
                            """)
                    .shot("screens/GOOGLE_SIGN_IN.png")
                    .from(Screens.PASSWORDS_ACCOUNTS.addAccount);
        }
    }

    public static final GoogleSignIn GOOGLE_SIGN_IN = new GoogleSignIn();

    private Screens() {
    }
}
