package com.botmaker.googlesignin.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.plan.Goal;
import com.botmaker.sdk.api.signin.Accounts;
import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.signin.GoogleAccount;

/** What the bot wants: the dealt account on the instance, as BotMaker reads Android's accounts. */
@SdkValue(SdkValue.Id.GOALS)
public final class Goals {

    public static final Goal SIGNED_IN = Goal.of(Accounts.signedIn(GoogleAccount::login));

    private Goals() {}
}
