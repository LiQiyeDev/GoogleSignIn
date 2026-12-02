package com.botmaker.googlesignin.params.bot;

import com.botmaker.bot.params.Param;
import com.botmaker.sdk.api.signin.GoogleAccount;

/**
 * Parameters of this bot. Each method is one, whole: its name, its type and, as what it returns, its
 * value on this computer. This file is never versioned; its starting copy is.
 */
@Param
public class Google {

    public GoogleAccount account() {
        return GoogleAccount.of("");
    }
}
