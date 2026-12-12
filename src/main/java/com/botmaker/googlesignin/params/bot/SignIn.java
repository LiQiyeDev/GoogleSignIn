package com.botmaker.googlesignin.params.bot;

import com.botmaker.bot.params.Param;
import java.util.List;

/**
 * Parameters of this bot. Each method is one, whole: its name, its type and, as what it returns, its
 * starting value. A user's own values are kept outside the bot.
 */
@Param
public class SignIn {

    @GoogleSignInParam(GoogleSignInParam.Id.TWO_STEP_WAYS)
    public List<TwoStepWay> twoStepWays() {
        return List.of(TwoStepWay.TAP_YES, TwoStepWay.AUTHENTICATOR_CODE, TwoStepWay.SMS_CODE, TwoStepWay.BACKUP_CODE,
                TwoStepWay.SECURITY_CODE);
    }
}
