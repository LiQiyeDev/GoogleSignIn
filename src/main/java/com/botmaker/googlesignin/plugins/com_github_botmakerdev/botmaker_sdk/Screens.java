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
import com.botmaker.sdk.api.screens.Resend;
import com.botmaker.sdk.api.screens.Scrolling;
import com.botmaker.sdk.api.screens.Area;
import com.botmaker.sdk.api.screens.Scroll;
import com.botmaker.googlesignin.params.bot.TwoStepWay;
import com.botmaker.googlesignin.params.bot.SignIn;
import com.botmaker.sdk.api.screens.Verdict;
import com.botmaker.sdk.api.screens.State;
import com.botmaker.sdk.api.screens.Look;
import com.botmaker.sdk.api.geometry.Size;
import com.botmaker.sdk.api.geometry.Rect;
import com.botmaker.sdk.api.screens.Caption;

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
        public final Mark alreadyOnDeviceError = Mark.of(Pictures.ALREADY_ON_DEVICE_ERROR).absent();
        public final TextField emailField = TextField
                .beside(Pictures.SIGN_IN_TITLE, 0.0, 7.6)
                .clearing()
                .free()
                .submitting()
                .typesParameter(GoogleAccount::login);

        @Override
        public Setup setup() {
            return Setup
                    .named("Google sign in")
                    .variants(List.of(ScreenVariant.named("Left title")))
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
                    .alsoFrom(List.of(Way.of(Screens.CHOOSE_SIGN_IN.passwordChoice)))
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
                    .shot("screens/EMAIL_FIELD.png")
                    .takes(Duration.ofMillis(4200L))
                    .from(Screens.GOOGLE_SIGN_IN.emailField);
        }
    }

    public static final PasskeyScreenLock PASSKEY_SCREEN_LOCK = new PasskeyScreenLock();

    public static final class PasskeyDevice extends Screen {
        public final Mark whichDeviceTitle = Mark.of(Pictures.WHICH_DEVICE_TITLE);
        public final Button passkeyCloseButton = Button.of(Pictures.PASSKEY_CLOSE_BUTTON).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Passkey device")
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
                    .alsoFrom(List.of(Way.of(Screens.CANT_USE_PASSKEY.cantUsePasskeyOk)))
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
        public final Mark twoStepTitle = Mark.of(Pictures.TWO_STEP_TITLE).absent();
        public final Mark listTapYesChoice = Mark.of(Pictures.LIST_TAP_YES_CHOICE).absent();

        @Override
        public Setup setup() {
            return Setup
                    .named("Choose sign in")
                    .shot("screens/CHOOSE_SIGN_IN_2.png")
                    .takes(Duration.ofMillis(4000L))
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
        public final Mark checkYourPhoneNamedTitle = Mark.of(Pictures.CHECK_YOUR_PHONE_NAMED_TITLE).absent();

        @Override
        public Setup setup() {
            return Setup
                    .named("Two step choice")
                    .shot("screens/CHECK_YOUR_PHONE.png")
                    .takes(Duration.ofMillis(5500L))
                    .from(Screens.ENTER_PASSWORD.passwordField);
        }
    }

    public static final TwoStepChoice TWO_STEP_CHOICE = new TwoStepChoice();

    public static final class TwoStepList extends Screen {
        public final Button listTapYesChoice = Button.of(Pictures.LIST_TAP_YES_CHOICE).marking()
                .verdict(Verdict.never("pressed only by chooseTwoStepWay, in the account's twoStepWays order"))
                .looks(List.of(Look.of(Pictures.LIST_TAP_YES_CHOICE_GREYED, State.DISABLED)));
        public final Button listPasskeyChoice = Button
                .of(Pictures.LIST_PASSKEY_CHOICE)
                .never("starts the passkey flow, which needs a screen lock");
        public final Button listSecurityCodeChoice = Button
                .of(Pictures.LIST_SECURITY_CODE_CHOICE)
                .never("asks for a security code from another device");
        public final Button listOfflineCodeChoice = Button.of(Pictures.LIST_OFFLINE_CODE_CHOICE);
        public final Button listSmsCodeChoice = Button.of(Pictures.LIST_SMS_CODE_CHOICE).never("sends a code by SMS, rates apply")
                .looks(List.of(Look.of(Pictures.LIST_SMS_CODE_CHOICE_GREYED, State.DISABLED)));
        public final Button listBackupCodeChoice = Button.of(Pictures.LIST_BACKUP_CODE_CHOICE).never("spends one of the account's backup codes");
        public final Button listOtherWayChoice = Button
                .of(Pictures.LIST_OTHER_WAY_CHOICE)
                .never("leads to account recovery");
        public final Do chooseTwoStepWay = Do.pressFirst(SignIn::twoStepWays, TwoStepWay.TAP_YES, listTapYesChoice)
                .or(TwoStepWay.AUTHENTICATOR_CODE, listOfflineCodeChoice).or(TwoStepWay.SMS_CODE, listSmsCodeChoice)
                .or(TwoStepWay.BACKUP_CODE, listBackupCodeChoice).or(TwoStepWay.SECURITY_CODE, listSecurityCodeChoice)
                .spentIf(Texts.TOO_MANY_FAILED_ATTEMPTS).onSight().serves(Goals.SIGNED_IN);

        @Override
        public Setup setup() {
            return Setup
                    .named("Two step list")
                    .shot("screens/TWO_STEP_DOWN_ARROW.png")
                    .takes(Duration.ofMillis(3500L))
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
        public final Button resendItLink = Button.of(Pictures.RESEND_IT_LINK).tried();
        public final Mark checkYourDeviceTitle = Mark.of(Pictures.CHECK_YOUR_DEVICE_TITLE);
        public final Scrolling resendItLinkArea = Scrolling.of(Area.ofFrame(0.058, 0.033, 0.865, 0.853), Scroll.wheel(-5).most(30))
                .content("screens/CHECK_YOUR_PHONE@resendItLinkArea.png").tall(1.11).tried()
                .holding(List.of(Pictures.RESEND_IT_LINK));
        public final Do chooseCodeWay = Do.pressFirst(SignIn::twoStepWays, TwoStepWay.SMS_CODE, tryAnotherWayLink)
                .or(TwoStepWay.AUTHENTICATOR_CODE, tryAnotherWayLink).or(TwoStepWay.BACKUP_CODE, tryAnotherWayLink)
                .or(TwoStepWay.SECURITY_CODE, tryAnotherWayLink).staysFor(TwoStepWay.TAP_YES).onSight()
                .serves(Goals.SIGNED_IN);
        @Override
        public Setup setup() {
            return Setup
                    .named("Check your phone")
                    .variants(List
                            .of(
                                    ScreenVariant
                                            .named("Phone named")
                                            .markers(List.of(Pictures.CHECK_YOUR_PHONE_NAMED_TITLE))
                                            .standalone()
                                            .shot("screens/CHECK_YOUR_PHONE@phone-named.png")))
                    .alsoFrom(List.of(Way.of(Screens.ENTER_PASSWORD.passwordField)))
                    .loads(Duration.ofMillis(120000L))
                    .needsYou(NeedsYou.ELSEWHERE)
                    .resends(Resend.of(Screens.CHECK_YOUR_PHONE.resendItLink, Duration.ofMillis(45000L), 2))
                    .says("Tap Yes on the notification on your phone")
                    .shot("screens/CHECK_YOUR_PHONE_2.png")
                    .takes(Duration.ofMillis(7800L))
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
        public final Hotkey keyEsc = Hotkey.of(Key.ESCAPE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Google services")
                    .shot("screens/GOOGLE_SERVICES.png")
                    .takes(Duration.ofMillis(8000L))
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
                    .refuses(Refusal.NO_SUCH_ACCOUNT)
                    .shot("screens/ACCOUNT_NOT_FOUND.png")
                    .after(Screens.GOOGLE_SIGN_IN);
        }
    }

    public static final AccountNotFound ACCOUNT_NOT_FOUND = new AccountNotFound();

    public static final class AlreadyOnDevice extends Screen {
        public final Mark alreadyOnDeviceError = Mark.of(Pictures.ALREADY_ON_DEVICE_ERROR);

        @Override
        public Setup setup() {
            return Setup.named("Already on device").shot("screens/ALREADY_ON_DEVICE.png").after(Screens.GOOGLE_SIGN_IN);
        }
    }

    public static final AlreadyOnDevice ALREADY_ON_DEVICE = new AlreadyOnDevice();

    public static final class WrongPassword extends Screen {
        public final Mark wrongPasswordError = Mark.of(Pictures.WRONG_PASSWORD_ERROR);

        @Override
        public Setup setup() {
            return Setup
                    .named("Wrong password")
                    .refuses(Refusal.WRONG_PASSWORD)
                    .shot("screens/WRONG_PASSWORD.png")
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
                    .refuses(Refusal.REFUSED)
                    .shot("screens/SIGN_IN_STOPPED.png")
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

    public static final class CantUsePasskey extends Screen {
        public final Mark cantUsePasskeyTitle = Mark.of(Pictures.CANT_USE_PASSKEY_TITLE);
        public final Button cantUsePasskeyOk = Button.of(Pictures.CANT_USE_PASSKEY_OK).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("Cant use passkey")
                    .allCut()
                    .notes("""
                            Play services 23.18.18 shows this sheet after the email when the account prefers a passkey and the device has no screen lock.
                            OK leads to Passkey confirm, whose Try another way reaches the password.\
                            """)
                    .shot("screens/CANT_USE_PASSKEY.png")
                    .from(Screens.GOOGLE_SIGN_IN.emailField);
        }
    }

    public static final CantUsePasskey CANT_USE_PASSKEY = new CantUsePasskey();

    public static final class TooManyAttempts extends Screen {
        public final Mark tooManyAttemptsTitle = Mark.of(Pictures.TOO_MANY_ATTEMPTS_TITLE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Too many attempts")
                    .refuses(Refusal.REFUSED)
                    .rests(Duration.ofMillis(10800000L))
                    .shot("screens/TOO_MANY_ATTEMPTS.png")
                    .from(Screens.TWO_STEP_LIST.listTapYesChoice);
        }
    }

    public static final TooManyAttempts TOO_MANY_ATTEMPTS = new TooManyAttempts();

    public static final class AccountAdded extends Screen {
        public final Mark accountAddedTitle = Mark.of(Pictures.ACCOUNT_ADDED_TITLE);
        public final Button accountAddedNext = Button.of(Pictures.ACCOUNT_ADDED_NEXT).free();

        @Override
        public Setup setup() {
            return Setup.named("Account added").allCut().back(Screens.ACCOUNT_ADDED.accountAddedNext).notes("""
                    Back on Google services shows this page: the account is already added.
                    NEXT returns to Google services.\
                    """).shot("screens/ACCOUNT_ADDED.png").from(Screens.GOOGLE_SERVICES.keyEsc);
        }
    }

    public static final AccountAdded ACCOUNT_ADDED = new AccountAdded();

    public static final class SecurityCodeEntry extends Screen {
        public final Mark chooseAnAccountToGetYourCode = Mark
                .of(Caption.of(Texts.CHOOSE_AN_ACCOUNT_TO_GET_YOUR_CO, Area.between(Pictures.TRY_ANOTHER_WAY_LINK,
                        new Rect(new Point(52, 1650), new Size(304, 62)), new Rect(90, 1210, 700, 52))));

        @Override
        public Setup setup() {
            return Setup
                    .named("Security code entry")
                    .from(Screens.TWO_STEP_LIST.listOfflineCodeChoice)
                    .needsYou(NeedsYou.ON_SCREEN)
                    .says("Get a security code from the Google settings of your other device, type it in Enter code, then press Next.");
        }
    }

    public static final SecurityCodeEntry SECURITY_CODE_ENTRY = new SecurityCodeEntry();

    private Screens() {
    }
}
