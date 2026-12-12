package com.botmaker.googlesignin.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.Run;
import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.bot.Launcher;
import java.util.List;
import com.botmaker.sdk.api.geometry.Size;
import com.botmaker.sdk.api.screens.Shades;
import com.botmaker.sdk.api.bot.GameVm;
import com.botmaker.sdk.api.bot.ReferenceVersion;
import com.botmaker.sdk.api.bot.Renderer;
import com.botmaker.sdk.api.bot.GameVersion;
import com.botmaker.sdk.api.bot.GameUpdates;
import com.botmaker.sdk.api.plan.Plan;

/** The BotMaker SDK's values for this bot, each an {@code @SdkValue} the SDK reads off this class. */
public final class Sdk {

    /**
     * No home of the bot's: at start-up and after anything unexpected the run walks back to the map's root, the
     * email page, and signs in from there.
     */
    @SdkValue(SdkValue.Id.RUN)
    public static Run run() {
        return Run.of();
    }

    @SdkValue(SdkValue.Id.LAUNCH_TARGETS)
    public static List<Launcher> launchTargets() {
        return List
                .of(Launcher.of("emu-app:com.google.android.gms#google-sign-in"),
                        Launcher.of("emu-app:com.android.settings@Waydroid"));
    }

    @SdkValue(SdkValue.Id.SCREEN)
    public static Size screen() {
        return new Size(1080, 1920);
    }

    @SdkValue(SdkValue.Id.SHADES)
    public static Shades shades() {
        return Shades.of();
    }

    @SdkValue(SdkValue.Id.VM)
    public static GameVm vm() {
        return GameVm.of("");
    }

    @SdkValue(SdkValue.Id.GUARD_WORDS)
    public static List<String> guardWords() {
        return List.of();
    }

    @SdkValue(SdkValue.Id.REFERENCE_DEVICE)
    public static ReferenceVersion referenceDevice() {
        return ReferenceVersion.ANDROID_34_V2;
    }

    @SdkValue(SdkValue.Id.RENDERER)
    public static Renderer renderer() {
        return Renderer.FAST;
    }

    @SdkValue(SdkValue.Id.MAPPED_ON)
    public static List<GameVersion> mappedOn() {
        return List
                .of(GameVersion
                        .of("com.google.android.gms", 231818047L, "23.18.18")
                        .signedBy("7ce83c1b71f3d572fed04c8d40c5cb10ff75e6d87d9df6fbd53f0468c2905053"));
    }

    @SdkValue(SdkValue.Id.GAME_UPDATES)
    public static GameUpdates gameUpdates() {
        return GameUpdates.FOLLOWS_LATEST;
    }

    @SdkValue(SdkValue.Id.KEEPS_STATE)
    public static Boolean keepsState() {
        return false;
    }

    @SdkValue(SdkValue.Id.SETUP_PLAN)
    public static Plan setupPlan() {
        return Plan.NONE;
    }

    private Sdk() {
    }
}
