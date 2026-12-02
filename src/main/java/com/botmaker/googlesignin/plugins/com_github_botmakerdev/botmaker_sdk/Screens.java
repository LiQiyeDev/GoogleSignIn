package com.botmaker.googlesignin.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.bot.params.Params;
import com.botmaker.sdk.api.screens.Button;
import com.botmaker.sdk.api.screens.Do;
import com.botmaker.sdk.api.screens.Mark;
import com.botmaker.sdk.api.screens.Screen;
import com.botmaker.sdk.api.screens.Setup;
import com.botmaker.sdk.api.signin.Refusal;
import com.botmaker.sdk.api.geometry.Point;
import com.botmaker.sdk.api.signin.Account;
import java.time.Duration;
import com.botmaker.sdk.api.screens.Hotkey;
import com.botmaker.sdk.api.input.Key;
import com.botmaker.sdk.api.screens.NeedsYou;
import com.botmaker.sdk.api.plan.Goal;
import com.botmaker.sdk.api.signin.Accounts;
import java.util.List;
import com.botmaker.sdk.api.screens.Way;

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

    public static final class GoogleSignIn extends Screen {
        public final Mark signInTitle = Mark.of(Pictures.SIGN_IN_TITLE);
        public final Button emailField = null;

        @Override
        public Setup setup() {
            return Setup.named("Google sign in").shot("screens/GOOGLE_SIGN_IN.png");
        }
    }

    public static final GoogleSignIn GOOGLE_SIGN_IN = new GoogleSignIn();

    public static final class EnterPassword extends Screen {
        public final Mark showPassword = Mark.of(Pictures.SHOW_PASSWORD);
        public final Button passwordField = null;
        public final Do typePassword = Do.press(passwordField).serves(Goals.SIGNED_IN);
        public final Button showPasswordButton = null;

        @Override
        public Setup setup() {
            return Setup
                    .named("Enter password")
                    .alsoFrom(List.of(Way.of(Screens.CHOOSE_SIGN_IN.passwordChoice)))
                    .takes(Duration.ofMillis(5100L))
                    .shot("screens/WELCOME.png")
                    .from(Screens.GOOGLE_SIGN_IN.emailField);
        }
    }

    public static final EnterPassword ENTER_PASSWORD = new EnterPassword();

    public static final class GoogleTerms extends Screen {
        public final Mark showPassword = Mark.of(Pictures.SHOW_PASSWORD).absent();
        public final Button iAgreeButton = null;
        public final Do agreeTerms = Do.press(iAgreeButton).serves(Goals.SIGNED_IN);
        public final Mark welcomeTitle = Mark.of(Pictures.WELCOME_TITLE);
        public final Do agreeFirst = Do.press(iAgreeButton).serves(Goals.SIGNED_IN).first();

        @Override
        public Setup setup() {
            return Setup
                    .named("Google terms")
                    .alsoFrom(List.of(Way.onItsOwn(Screens.CHECK_YOUR_PHONE)))
                    .shot("screens/AFTER_PASSWORD.png")
                    .from(Screens.ENTER_PASSWORD.passwordField);
        }
    }

    public static final GoogleTerms GOOGLE_TERMS = new GoogleTerms();

    public static final class HomeAddress extends Screen {
        public final Mark homeAddressTitle = Mark.of(Pictures.HOME_ADDRESS_TITLE);
        public final Button skipButton = null;
        public final Do skipAddress = Do.press(skipButton).serves(Goals.SIGNED_IN);

        @Override
        public Setup setup() {
            return Setup.named("Home address").shot("screens/HOME_ADDRESS.png").from(Screens.GOOGLE_TERMS.iAgreeButton);
        }
    }

    public static final HomeAddress HOME_ADDRESS = new HomeAddress();

    public static final class PasskeyScreenLock extends Screen {
        public final Mark passkeySheetTitle = Mark.of(Pictures.PASSKEY_SHEET_TITLE);
        public final Button differentDeviceButton = null;
        public final Button setScreenLockButton = null;

        @Override
        public Setup setup() {
            return Setup
                    .named("Passkey screen lock")
                    .takes(Duration.ofMillis(4200L))
                    .shot("screens/EMAIL_FIELD.png")
                    .from(Screens.GOOGLE_SIGN_IN.emailField);
        }
    }

    public static final PasskeyScreenLock PASSKEY_SCREEN_LOCK = new PasskeyScreenLock();

    public static final class PasskeyDevice extends Screen {
        public final Mark whichDeviceTitle = Mark.of(Pictures.WHICH_DEVICE_TITLE);
        public final Button passkeyCloseButton = null;

        @Override
        public Setup setup() {
            return Setup
                    .named("Passkey device")
                    .back(Screens.PASSKEY_DEVICE.passkeyCloseButton)
                    .takes(Duration.ofMillis(3300L))
                    .shot("screens/PASSKEY_DEVICE.png")
                    .from(Screens.PASSKEY_SCREEN_LOCK.differentDeviceButton);
        }
    }

    public static final PasskeyDevice PASSKEY_DEVICE = new PasskeyDevice();

    public static final class PasskeyConfirm extends Screen {
        public final Mark passkeyConfirmHeading = Mark.of(Pictures.PASSKEY_CONFIRM_HEADING);
        public final Button tryAnotherWayLink = null;
        public final Button passkeyContinueButton = null;

        @Override
        public Setup setup() {
            return Setup
                    .named("Passkey confirm")
                    .takes(Duration.ofMillis(3500L))
                    .shot("screens/CHOOSE_SIGN_IN.png")
                    .from(Screens.PASSKEY_DEVICE.passkeyCloseButton);
        }
    }

    public static final PasskeyConfirm PASSKEY_CONFIRM = new PasskeyConfirm();

    public static final class ChooseSignIn extends Screen {
        public final Mark chooseHowHeading = Mark.of(Pictures.CHOOSE_HOW_HEADING);
        public final Button passwordChoice = null;
        public final Button passkeyChoice = null;
        public final Button otherWayChoice = null;

        @Override
        public Setup setup() {
            return Setup
                    .named("Choose sign in")
                    .takes(Duration.ofMillis(4000L))
                    .shot("screens/CHOOSE_SIGN_IN_2.png")
                    .from(Screens.PASSKEY_CONFIRM.tryAnotherWayLink);
        }
    }

    public static final ChooseSignIn CHOOSE_SIGN_IN = new ChooseSignIn();

    public static final class SessionEnded extends Screen {
        public final Mark notSignedInTitle = Mark.of(Pictures.NOT_SIGNED_IN_TITLE);
        public final Button tryAgainButton = null;

        @Override
        public Setup setup() {
            return Setup
                    .named("Session ended")
                    .back(Screens.SESSION_ENDED.tryAgainButton)
                    .popup()
                    .shot("screens/SESSION_ENDED.png");
        }
    }

    public static final SessionEnded SESSION_ENDED = new SessionEnded();

    public static final class TwoStepChoice extends Screen {
        public final Mark twoStepTitle = Mark.of(Pictures.TWO_STEP_TITLE);
        public final Button twoStepPasskeyChoice = null;
        public final Button securityCodeChoice = null;
        public final Button twoStepDownArrow = null;
        public final Mark checkYourDeviceTitle = Mark.of(Pictures.CHECK_YOUR_DEVICE_TITLE).absent();

        @Override
        public Setup setup() {
            return Setup
                    .named("Two step choice")
                    .takes(Duration.ofMillis(5500L))
                    .shot("screens/CHECK_YOUR_PHONE.png")
                    .from(Screens.ENTER_PASSWORD.passwordField);
        }
    }

    public static final TwoStepChoice TWO_STEP_CHOICE = new TwoStepChoice();

    public static final class TwoStepList extends Screen {
        public final Mark twoStepOnHeading = Mark.of(Pictures.TWO_STEP_ON_HEADING);
        public final Button listTapYesChoice = null;
        public final Button listPasskeyChoice = null;
        public final Button listSecurityCodeChoice = null;
        public final Button listOfflineCodeChoice = null;
        public final Button listSmsCodeChoice = null;
        public final Button listBackupCodeChoice = null;
        public final Button listOtherWayChoice = null;

        @Override
        public Setup setup() {
            return Setup
                    .named("Two step list")
                    .takes(Duration.ofMillis(3500L))
                    .shot("screens/TWO_STEP_DOWN_ARROW.png")
                    .from(Screens.TWO_STEP_CHOICE.twoStepDownArrow);
        }
    }

    public static final TwoStepList TWO_STEP_LIST = new TwoStepList();

    public static final class CheckYourPhone extends Screen {
        public final Mark checkYourDeviceTitle = Mark.of(Pictures.CHECK_YOUR_DEVICE_TITLE);
        public final Button tryAnotherWayLink = null;
        public final Button twoStepDownArrowCheckYourPhone = null;
        public final Button resendItLink = null;

        @Override
        public Setup setup() {
            return Setup
                    .named("Check your phone")
                    .loads(Duration.ofMillis(120000L))
                    .takes(Duration.ofMillis(7800L))
                    .shot("screens/CHECK_YOUR_PHONE_2.png")
                    .needsYou(NeedsYou.ELSEWHERE)
                    .says("Tap Yes on the notification on your phone")
                    .from(Screens.TWO_STEP_LIST.listTapYesChoice);
        }
    }

    public static final CheckYourPhone CHECK_YOUR_PHONE = new CheckYourPhone();

    private Screens() {
    }
}
