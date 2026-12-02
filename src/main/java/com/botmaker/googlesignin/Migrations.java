package com.botmaker.googlesignin;

import com.botmaker.sdk.api.screens.Button;
import com.botmaker.bot.params.Params.Of;
import com.botmaker.sdk.api.vision.ImageTemplate;
import com.botmaker.plugin.api.meta.Migrate;
import com.botmaker.plugin.api.meta.Refactor;

/**
 * How this bot moves off the API its plugins changed (Review ▸ Migrate…).
 * <p>Each @Migrate method names one old method, constructor, field or type by its own signature, and its
 * body is what each use becomes. BotMaker reads it and never runs it; the bot never calls it. Delete a
 * method, or this class, once nothing uses its old element.
 */
public final class Migrations {
    private Migrations() {
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button typesParameter(@Migrate.Self Button self, Of of) {
        return self;
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button submitting(@Migrate.Self Button self) {
        return self;
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button free(@Migrate.Self Button self) {
        return self;
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button clearing(@Migrate.Self Button self) {
        return self;
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button beside(ImageTemplate imageTemplate, double value, double value2) {
        return null;
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button typesSecret(@Migrate.Self Button self, Of of) {
        return self;
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button never(@Migrate.Self Button self, String string) {
        return self;
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button marking(@Migrate.Self Button self) {
        return self;
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button tried(@Migrate.Self Button self) {
        return self;
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button of(ImageTemplate imageTemplate) {
        return null;
    }

    @Refactor("write the replacement")
    @Migrate(Button.class)
    static Button leaving(@Migrate.Self Button self) {
        return self;
    }
}
