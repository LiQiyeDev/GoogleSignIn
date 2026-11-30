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
        public final Button learnmore = Button.of(Elements.LEARNMORE).info().free();
        public final Button identifierid = Button
                .of(Elements.IDENTIFIERID)
                .marking()
                .clearing()
                .free()
                .submitting()
                .typesParameter(Account::login);
        public final Button forgotEmail = Button
                .of(Elements.FORGOT_EMAIL_2)
                .never("account recovery; the account book holds the address");
        public final Button next = Button.of(Elements.NEXT).tried().free();
        public final Button createAccount = Button
                .of(Elements.CREATE_ACCOUNT)
                .never("creates a new Google account; this bot signs in an existing one");

        @Override
        public Setup setup() {
            return Setup
                    .named("GOOGLE_SIGN_IN")
                    .start()
                    .notes("""
                            learnmore: Changes text "Close" shown; #learnMore hidden; #identifierId hidden; text "Forgot email?" hidden; text "Next" hidden; text "Create account" hidden
                            close: Changes #learnMore shown; #identifierId shown; text "Forgot email?" shown; text "Next" shown; text "Create account" shown; text "Close" hidden
                            identifierid: Does nothing a visitor sees\
                            """)
                    .shot("screens/GOOGLE_SIGN_IN.png");
        }
    }

    public static final GoogleSignIn GOOGLE_SIGN_IN = new GoogleSignIn();

    public static final class Learnmore extends Screen {
        public final Mark yourDeviceWorksBetterWithAGoogleAccount = Mark.of(Elements.YOUR_DEVICE_WORKS_BETTER_WITH_A);
        public final Button close = Button.of(Elements.CLOSE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Learnmore")
                    .back(Screens.LEARNMORE.close)
                    .takes(Duration.ofMillis(4200L))
                    .shot("screens/LEARNMORE.png")
                    .from(Screens.GOOGLE_SIGN_IN.learnmore);
        }
    }

    public static final Learnmore LEARNMORE = new Learnmore();

    public static final class PasskeyScreenLock extends Screen {
        public final Button useADifferentDevice = Button.of(Elements.CANCEL_OR_USE_ANOTHER_DEVICE_BUT).marking();
        public final Button setUpScreenLock = Button
                .of(Elements.CONTINUE_BUTTON)
                .never("changes the device's screen lock; the bot signs in with the password");
        public final Hotkey keyEsc = Hotkey.of(Key.ESCAPE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Passkey screen lock")
                    .takes(Duration.ofMillis(5300L))
                    .shot("screens/IDENTIFIERID.png")
                    .from(Screens.GOOGLE_SIGN_IN.identifierid);
        }
    }

    public static final PasskeyScreenLock PASSKEY_SCREEN_LOCK = new PasskeyScreenLock();

    public static final class UseYourPasskey extends Screen {
        public final Mark yourDeviceWillAskForYourFingerprintFaceOrScreenLock = Mark
                .of(Elements.YOUR_DEVICE_WILL_ASK_FOR_YOUR_FI);
        public final Button tryAnotherWay = Button.of(Elements.TRY_ANOTHER_WAY);
        public final Button continueInput = Button.of(Elements.CONTINUE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Use your passkey")
                    .takes(Duration.ofMillis(4000L))
                    .from(Screens.PASSKEY_SCREEN_LOCK.keyEsc);
        }
    }

    public static final UseYourPasskey USE_YOUR_PASSKEY = new UseYourPasskey();

    public static final class ChooseHowYouWantToSignIn extends Screen {
        public final Mark chooseHowYouWantToSignIn = Mark.of(Elements.CHOOSE_HOW_YOU_WANT_TO_SIGN_IN);
        public final Button enterYourPassword = Button.of(Elements.ENTER_YOUR_PASSWORD);
        public final Button useYourPasskey = Button
                .of(Elements.USE_YOUR_PASSKEY)
                .never("needs a screen lock the bot never sets up");
        public final Button tryAnotherWay = Button
                .of(Elements.TRY_ANOTHER_WAY_2)
                .never("recovery by phone or another device; the bot signs in with the password");
        public final Mark youHave2StepVerificationTurnedOn = Mark
                .of(Elements.YOU_HAVE_2_STEP_VERIFICATION_TUR)
                .absent();

        @Override
        public Setup setup() {
            return Setup
                    .named("Choose how you want to sign in")
                    .takes(Duration.ofMillis(4300L))
                    .shot("screens/CHOOSE_HOW_YOU_WANT_TO_SIGN_IN.png")
                    .from(Screens.USE_YOUR_PASSKEY.tryAnotherWay);
        }
    }

    public static final ChooseHowYouWantToSignIn CHOOSE_HOW_YOU_WANT_TO_SIGN_IN = new ChooseHowYouWantToSignIn();

    public static final class EnterYourPassword extends Screen {
        public final Button passwordField = Button
                .of(Elements.PASSWORD)
                .marking()
                .clearing()
                .submitting()
                .typesSecret(Account::password);
        public final Mark enterYourPassword = Mark.of(Elements.ENTER_YOUR_PASSWORD);

        @Override
        public Setup setup() {
            return Setup
                    .named("Enter your password")
                    .alsoFrom(List.of(Way.of(Screens.GOOGLE_SIGN_IN.identifierid)))
                    .takes(Duration.ofMillis(5200L))
                    .shot("screens/ENTER_YOUR_PASSWORD.png")
                    .from(Screens.CHOOSE_HOW_YOU_WANT_TO_SIGN_IN.enterYourPassword);
        }
    }

    public static final EnterYourPassword ENTER_YOUR_PASSWORD = new EnterYourPassword();

    public static final class Page extends Screen {
        public final Mark youHave2StepVerificationTurnedOn = Mark.of(Elements.YOU_HAVE_2_STEP_VERIFICATION_TUR);
        public final Button useYourPasskey = Button
                .of(Elements.USE_YOUR_PASSKEY)
                .never("this device has no screen lock, so no passkey");
        public final Button tapYesOnYourPhoneOrTablet = Button.of(Elements.TAP_YES_ON_YOUR_PHONE_OR_TABLET).free();
        public final Button getAOneTimeSecurityCodeSignInOnAnotherDeviceWithYourPasskeyOrSecurityKeyToGetACode = Button
                .of(Elements.GET_A_ONE_TIME_SECURITY_CODE_SIG)
                .never("needs another signed-in device to show a code");

        @Override
        public Setup setup() {
            return Setup
                    .named("2-Step Verification")
                    .shot("screens/PAGE.png")
                    .from(Screens.ENTER_YOUR_PASSWORD.passwordField);
        }
    }

    public static final Page PAGE = new Page();

    public static final class CheckYourPhone extends Screen {
        public final Mark checkYourDevice = Mark.of(Elements.CHECK_YOUR_DEVICE);

        @Override
        public Setup setup() {
            return Setup
                    .named("Check your phone")
                    .alsoFrom(List.of(Way.of(Screens.ENTER_YOUR_PASSWORD.passwordField)))
                    .takes(Duration.ofMillis(4100L))
                    .shot("screens/CHECK_YOUR_PHONE.png")
                    .needsYou(NeedsYou.ELSEWHERE)
                    .says("Tap the number on your phone")
                    .from(Screens.PAGE.tapYesOnYourPhoneOrTablet);
        }
    }

    public static final CheckYourPhone CHECK_YOUR_PHONE = new CheckYourPhone();

    public static final class GoogleTerms extends Screen {
        public final Mark googlePlayTermsOfService = Mark.of(Elements.GOOGLE_PLAY_TERMS_OF_SERVICE);
        public final Button iAgree = Button.of(Elements.I_AGREE).free();

        @Override
        public Setup setup() {
            return Setup.named("Google Terms").after(Screens.CHECK_YOUR_PHONE);
        }
    }

    public static final GoogleTerms GOOGLE_TERMS = new GoogleTerms();

    public static final class GoogleServices extends Screen {
        public final Mark backUpDeviceData = Mark.of(Elements.BACK_UP_DEVICE_DATA);
        public final Button more = Button.of(Elements.MORE).tried().free();
        public final Button accept = Button.of(Elements.ACCEPT).leaving().free();
        public final Do finishSignIn = Do.press(Button.of(Elements.ACCEPT).leaving().free())
                .serves(Goal.of(Accounts.signedIn(Account::login)));
        public final Do signIn = Do.press(accept).serves(Goals.SIGNED_IN);

        @Override
        public Setup setup() {
            return Setup.named("Google services").from(Screens.GOOGLE_TERMS.iAgree);
        }
    }

    public static final GoogleServices GOOGLE_SERVICES = new GoogleServices();

    public static final class Identifierid extends Screen {
        @Override
        public Setup setup() {
            return Setup
                    .named("Identifierid")
                    .takes(Duration.ofMillis(4500L))
                    .shot("screens/IDENTIFIERID_2.png")
                    .from(Screens.GOOGLE_SIGN_IN.identifierid);
        }
    }

    public static final Identifierid IDENTIFIERID = new Identifierid();

    private Screens() {
    }
}
