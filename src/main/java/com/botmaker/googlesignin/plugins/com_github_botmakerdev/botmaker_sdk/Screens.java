package com.botmaker.googlesignin.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.bot.params.Params;
import com.botmaker.sdk.api.screens.Button;
import com.botmaker.sdk.api.screens.Do;
import com.botmaker.sdk.api.screens.Mark;
import com.botmaker.sdk.api.screens.Screen;
import com.botmaker.sdk.api.screens.Setup;
import com.botmaker.sdk.api.screens.TextField;
import com.botmaker.sdk.api.signin.Refusal;
import com.botmaker.sdk.api.geometry.Point;
import com.botmaker.sdk.api.signin.GoogleAccount;
import java.time.Duration;
import com.botmaker.sdk.api.screens.Hotkey;
import com.botmaker.sdk.api.input.Key;
import com.botmaker.sdk.api.screens.NeedsYou;
import com.botmaker.sdk.api.plan.Goal;
import com.botmaker.sdk.api.signin.Accounts;
import java.util.List;
import com.botmaker.sdk.api.screens.Way;
import com.botmaker.sdk.api.screens.ScreenVariant;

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
        public final Mark accountNotFoundError = Mark.of(Pictures.ACCOUNT_NOT_FOUND_ERROR).absent();
        public final Mark accountNotFoundErrorLow = Mark.of(Pictures.ACCOUNT_NOT_FOUND_ERROR_LOW).absent();
        public final Mark alreadyOnDeviceError = Mark.of(Pictures.ALREADY_ON_DEVICE_ERROR).absent();
        public final Mark alreadyOnDeviceErrorLow = Mark.of(Pictures.ALREADY_ON_DEVICE_ERROR_LOW).absent();
        public final TextField emailField = TextField
                .beside(Pictures.SIGN_IN_TITLE, 0.0, 7.6)
                .clearing()
                .free()
                .submitting()
                .typesParameter(GoogleAccount::login);
        public final TextField emailFieldLeft = TextField.of(Pictures.EMAIL_FIELD_LEFT).clearing().free().submitting()
                .typesParameter(GoogleAccount::login);
        @Override
        public Setup setup() {
            return Setup
                    .named("Google sign in")
                    .variants(List
                            .of(ScreenVariant
                                    .named("Left title")
                                    .markers(List.of(Pictures.SIGN_IN_TITLE_LEFT))
                                    .inputs(List.of(Screens.GOOGLE_SIGN_IN.emailFieldLeft))))
                    .shot("screens/GOOGLE_SIGN_IN.png");
        }
    }

    public static final GoogleSignIn GOOGLE_SIGN_IN = new GoogleSignIn();

    public static final class EnterPassword extends Screen {
        public final Mark showPassword = Mark.of(Pictures.SHOW_PASSWORD);
        public final Mark wrongPasswordError = Mark.of(Pictures.WRONG_PASSWORD_ERROR).absent();
        public final TextField passwordField = TextField
                .beside(Pictures.SHOW_PASSWORD, 0.8, -2.4)
                .clearing()
                .free()
                .submitting()
                .typesSecret(GoogleAccount::password);
        public final Do typePassword = Do.press(passwordField).serves(Goals.SIGNED_IN);
        public final Button showPasswordButton = Button
                .beside(Pictures.SHOW_PASSWORD, 0.0, 0.0)
                .never("shows the typed password");

        @Override
        public Setup setup() {
            return Setup
                    .named("Enter password")
                    .alsoFrom(List
                            .of(Way.of(Screens.CHOOSE_SIGN_IN.passwordChoice),
                                    Way.of(Screens.GOOGLE_SIGN_IN.emailFieldLeft)))
                    .shot("screens/WELCOME.png")
                    .takes(Duration.ofMillis(5100L))
                    .from(Screens.GOOGLE_SIGN_IN.emailField);
        }
    }

    public static final EnterPassword ENTER_PASSWORD = new EnterPassword();

    public static final class GoogleTerms extends Screen {
        public final Mark showPassword = Mark.of(Pictures.SHOW_PASSWORD).absent();
        public final Button iAgreeButton = Button.of(Pictures.I_AGREE_BUTTON).marking().free();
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
        public final Button skipButton = Button.of(Pictures.SKIP_BUTTON).leaving().free();
        public final Do skipAddress = Do.press(skipButton).serves(Goals.SIGNED_IN);

        @Override
        public Setup setup() {
            return Setup.named("Home address").shot("screens/HOME_ADDRESS.png").from(Screens.GOOGLE_TERMS.iAgreeButton);
        }
    }

    public static final HomeAddress HOME_ADDRESS = new HomeAddress();

    public static final class PasskeyScreenLock extends Screen {
        public final Mark passkeySheetTitle = Mark.of(Pictures.PASSKEY_SHEET_TITLE);
        public final Button differentDeviceButton = Button.of(Pictures.DIFFERENT_DEVICE_BUTTON).free();
        public final Button setScreenLockButton = Button
                .of(Pictures.SET_SCREEN_LOCK_BUTTON)
                .never("would set a screen lock on the device");

        @Override
        public Setup setup() {
            return Setup
                    .named("Passkey screen lock")
                    .alsoFrom(List.of(Way.of(Screens.GOOGLE_SIGN_IN.emailFieldLeft)))
                    .shot("screens/EMAIL_FIELD.png")
                    .takes(Duration.ofMillis(4200L))
                    .from(Screens.GOOGLE_SIGN_IN.emailField);
        }
    }

    public static final PasskeyScreenLock PASSKEY_SCREEN_LOCK = new PasskeyScreenLock();

    public static final class PasskeyDevice extends Screen {
        public final Mark whichDeviceTitle = Mark.of(Pictures.WHICH_DEVICE_TITLE);
        public final Button passkeyCloseButton = Button.of(Pictures.PASSKEY_CLOSE_BUTTON).free();
        public final Button whichDeviceSheetClose = Button.of(Pictures.WHICH_DEVICE_SHEET_CLOSE).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Passkey device")
                    .variants(List
                            .of(ScreenVariant
                                    .named("Sheet")
                                    .markers(List.of(Pictures.WHICH_DEVICE_SHEET_TITLE))
                                    .inputs(List.of(Screens.PASSKEY_DEVICE.whichDeviceSheetClose))))
                    .back(Screens.PASSKEY_DEVICE.passkeyCloseButton)
                    .shot("screens/PASSKEY_DEVICE.png")
                    .takes(Duration.ofMillis(3300L))
                    .from(Screens.PASSKEY_SCREEN_LOCK.differentDeviceButton);
        }
    }

    public static final PasskeyDevice PASSKEY_DEVICE = new PasskeyDevice();

    public static final class PasskeyConfirm extends Screen {
        public final Mark passkeyConfirmHeading = Mark.of(Pictures.PASSKEY_CONFIRM_HEADING);
        public final Button tryAnotherWayLink = Button.of(Pictures.TRY_ANOTHER_WAY_LINK).free();
        public final Button passkeyContinueButton = Button
                .of(Pictures.PASSKEY_CONTINUE_BUTTON)
                .never("starts the passkey flow, which needs a screen lock");

        @Override
        public Setup setup() {
            return Setup
                    .named("Passkey confirm")
                    .alsoFrom(List.of(Way.of(Screens.PASSKEY_DEVICE.whichDeviceSheetClose)))
                    .shot("screens/CHOOSE_SIGN_IN.png")
                    .takes(Duration.ofMillis(3500L))
                    .from(Screens.PASSKEY_DEVICE.passkeyCloseButton);
        }
    }

    public static final PasskeyConfirm PASSKEY_CONFIRM = new PasskeyConfirm();

    public static final class ChooseSignIn extends Screen {
        public final Mark chooseHowHeading = Mark.of(Pictures.CHOOSE_HOW_HEADING);
        public final Button passwordChoice = Button.of(Pictures.PASSWORD_CHOICE).free();
        public final Button passkeyChoice = Button
                .of(Pictures.PASSKEY_CHOICE)
                .never("starts the passkey flow, which needs a screen lock");
        public final Button otherWayChoice = Button.of(Pictures.OTHER_WAY_CHOICE).never("leads to account recovery");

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
        public final Button tryAgainButton = Button.of(Pictures.TRY_AGAIN_BUTTON).free();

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
        public final Button twoStepPasskeyChoice = Button
                .of(Pictures.TWO_STEP_PASSKEY_CHOICE)
                .never("starts the passkey flow, which needs a screen lock");
        public final Button securityCodeChoice = Button
                .of(Pictures.SECURITY_CODE_CHOICE)
                .never("asks for a security code from another device");
        public final Button twoStepDownArrow = Button.of(Pictures.TWO_STEP_DOWN_ARROW).free();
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
        public final Button listTapYesChoice = Button.of(Pictures.LIST_TAP_YES_CHOICE).free();
        public final Button listPasskeyChoice = Button
                .of(Pictures.LIST_PASSKEY_CHOICE)
                .never("starts the passkey flow, which needs a screen lock");
        public final Button listSecurityCodeChoice = Button
                .of(Pictures.LIST_SECURITY_CODE_CHOICE)
                .never("asks for a security code from another device");
        public final Button listOfflineCodeChoice = Button
                .of(Pictures.LIST_OFFLINE_CODE_CHOICE)
                .never("asks for a security code from the phone");
        public final Button listSmsCodeChoice = Button
                .of(Pictures.LIST_SMS_CODE_CHOICE)
                .never("sends a code by SMS, rates apply");
        public final Button listBackupCodeChoice = Button
                .of(Pictures.LIST_BACKUP_CODE_CHOICE)
                .never("spends one of the account's backup codes");
        public final Button listOtherWayChoice = Button
                .of(Pictures.LIST_OTHER_WAY_CHOICE)
                .never("leads to account recovery");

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
        public final Button tryAnotherWayLink = Button
                .of(Pictures.TRY_ANOTHER_WAY_LINK)
                .never("gives up the prompt sent to the phone");
        public final Button twoStepDownArrowCheckYourPhone = Button
                .of(Pictures.TWO_STEP_DOWN_ARROW_CHECK_YOUR_PHONE)
                .tried()
                .free();
        public final Button resendItLink = Button
                .of(Pictures.RESEND_IT_LINK)
                .tried()
                .never("sends another prompt to the user's phone");
        public final Mark resendItGrey = Mark.of(Pictures.RESEND_IT_GREY);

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

    public static final class GoogleServices extends Screen {
        public final Mark googleServicesTitle = Mark.of(Pictures.GOOGLE_SERVICES_TITLE);
        public final Button servicesMoreButton = Button.of(Pictures.SERVICES_MORE_BUTTON).free().tried();
        public final Button servicesAcceptButton = Button
                .of(Pictures.SERVICES_ACCEPT_BUTTON)
                .free()
                .leaving()
                .occasional();
        public final Do acceptServices = Do.press(servicesAcceptButton).serves(Goals.SIGNED_IN).onSight();
        public final Do moreServices = Do.press(servicesMoreButton).serves(Goals.SIGNED_IN).onSight();

        @Override
        public Setup setup() {
            return Setup
                    .named("Google services")
                    .shot("screens/GOOGLE_SERVICES.png")
                    .from(Screens.GOOGLE_TERMS.iAgreeButton);
        }
    }

    public static final GoogleServices GOOGLE_SERVICES = new GoogleServices();

    public static final class AccountNotFound extends Screen {
        public final Mark accountNotFoundError = Mark.of(Pictures.ACCOUNT_NOT_FOUND_ERROR);

        @Override
        public Setup setup() {
            return Setup
                    .named("Account not found")
                    .variants(List
                            .of(ScreenVariant
                                    .named("Keyboard hidden")
                                    .markers(List.of(Pictures.ACCOUNT_NOT_FOUND_ERROR_LOW))))
                    .shot("screens/ACCOUNT_NOT_FOUND.png")
                    .refuses(Refusal.NO_SUCH_ACCOUNT)
                    .after(Screens.GOOGLE_SIGN_IN);
        }
    }

    public static final AccountNotFound ACCOUNT_NOT_FOUND = new AccountNotFound();

    public static final class AlreadyOnDevice extends Screen {
        public final Mark alreadyOnDeviceError = Mark.of(Pictures.ALREADY_ON_DEVICE_ERROR);

        @Override
        public Setup setup() {
            return Setup
                    .named("Already on device")
                    .variants(List
                            .of(ScreenVariant
                                    .named("Keyboard hidden")
                                    .markers(List.of(Pictures.ALREADY_ON_DEVICE_ERROR_LOW))))
                    .shot("screens/ALREADY_ON_DEVICE.png")
                    .after(Screens.GOOGLE_SIGN_IN);
        }
    }

    public static final AlreadyOnDevice ALREADY_ON_DEVICE = new AlreadyOnDevice();

    public static final class WrongPassword extends Screen {
        public final Mark wrongPasswordError = Mark.of(Pictures.WRONG_PASSWORD_ERROR);

        @Override
        public Setup setup() {
            return Setup
                    .named("Wrong password")
                    .shot("screens/WRONG_PASSWORD.png")
                    .refuses(Refusal.WRONG_PASSWORD)
                    .after(Screens.ENTER_PASSWORD);
        }
    }

    public static final WrongPassword WRONG_PASSWORD = new WrongPassword();

    public static final class SignInStopped extends Screen {
        public final Mark signInStoppedTitle = Mark.of(Pictures.SIGN_IN_STOPPED_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Sign-in stopped")
                    .shot("screens/SIGN_IN_STOPPED.png")
                    .refuses(Refusal.REFUSED)
                    .after(Screens.CHECK_YOUR_PHONE);
        }
    }

    public static final SignInStopped SIGN_IN_STOPPED = new SignInStopped();

    public static final class SignInWithEase extends Screen {
        public final Mark signInWithEaseTitle = Mark.of(Pictures.SIGN_IN_WITH_EASE_TITLE);
        public final Button signInWithEaseSkip = Button.of(Pictures.SIGN_IN_WITH_EASE_SKIP).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Sign in with ease")
                    .back(Screens.SIGN_IN_WITH_EASE.signInWithEaseSkip)
                    .popup()
                    .shot("screens/SIGN_IN_WITH_EASE.png");
        }
    }

    public static final SignInWithEase SIGN_IN_WITH_EASE = new SignInWithEase();

    private Screens() {
    }
}
