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

    public static final class GoogleSignIn extends Screen {
        public final Mark googleSignInTitle = Mark.of(Pictures.GOOGLE_SIGN_IN_TITLE);
        public final Button learnmore = Button.of(Elements.LEARNMORE).tried().free();
        public final Button identifierid = Button.of(Elements.IDENTIFIERID).marking().free().submitting().typesParameter(Login::email);
        public final Button forgotEmail = Button.of(Elements.FORGOT_EMAIL_2).free();
        public final Button next = Button.of(Elements.NEXT).free();
        public final Button createAccount = Button.of(Elements.CREATE_ACCOUNT).free();
        public final Button learnMoreClose = Button.of(Pictures.LEARN_MORE_CLOSE).free();
        public final Button close = Button.of(Elements.CLOSE).tried().free();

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

    public static final class PasskeyScreenLock extends Screen {
        public final Mark passkeyScreenLockTitle = Mark.of(Pictures.PASSKEY_SCREEN_LOCK_TITLE);
        public final Button touchOutside = Button.of(Elements.ABOVE_SHEET).free();
        public final Button cancelOrUseAnotherDeviceButton = Button.of(Elements.CANCEL_OR_USE_ANOTHER_DEVICE_BUT).marking().free();
        public final Button continueButton = Button.of(Elements.CONTINUE_BUTTON).free();

        @Override
        public Setup setup() {
            return Setup.named("PASSKEY_SCREEN_LOCK").from(Screens.GOOGLE_SIGN_IN.identifierid);
        }
    }

    public static final PasskeyScreenLock PASSKEY_SCREEN_LOCK = new PasskeyScreenLock();

    public static final class PasskeyConfirm extends Screen {
        public final Mark passkeyConfirmTitle = Mark.of(Pictures.PASSKEY_CONFIRM_TITLE);
        public final Button continueInput = Button.of(Elements.CONTINUE).marking().free();
        public final Button tryAnotherWay = Button.of(Elements.TRY_ANOTHER_WAY).free();
        public final Mark cancelOrUseAnotherDeviceButton = Mark.of(Elements.CANCEL_OR_USE_ANOTHER_DEVICE_BUT).absent();

        @Override
        public Setup setup() {
            return Setup.named("PASSKEY_CONFIRM").from(Screens.GOOGLE_SIGN_IN.identifierid);
        }
    }

    public static final PasskeyConfirm PASSKEY_CONFIRM = new PasskeyConfirm();

    public static final class ChooseSignIn extends Screen {
        public final Mark chooseSignInTitle = Mark.of(Pictures.CHOOSE_SIGN_IN_TITLE);
        public final Button useYourPasskeyBut = Button.of(Pictures.USE_YOUR_PASSKEY_BUT).free();
        public final Button enterYourPasswordBut = Button.of(Pictures.ENTER_YOUR_PASSWORD_BUT).free();
        public final Button tryAnotherWayBut = Button.of(Pictures.TRY_ANOTHER_WAY_BUT).free();
        public final Button useYourPasskey = Button.of(Elements.USE_YOUR_PASSKEY).free();
        public final Button enterYourPassword = Button.of(Elements.ENTER_YOUR_PASSWORD).marking().free();
        public final Button tryAnotherWay = Button.of(Elements.TRY_ANOTHER_WAY_2).free();

        @Override
        public Setup setup() {
            return Setup.named("CHOOSE_SIGN_IN").from(Screens.PASSKEY_CONFIRM.tryAnotherWay);
        }
    }

    public static final ChooseSignIn CHOOSE_SIGN_IN = new ChooseSignIn();

    private Screens() {
    }
}
