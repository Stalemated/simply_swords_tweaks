package com.stalemated.simplytweaks;

import com.stalemated.lib.client.SLibConfigScreens;
import com.stalemated.simplytweaks.config.SimplySwordsTweaksConfigScreen;

//? if fabric
import net.fabricmc.api.ClientModInitializer;

public final class SimplySwordsTweaksClient //? if fabric
implements ClientModInitializer
{
    //? if fabric {
    @Override
    public void onInitializeClient() {
        init();
    }
    //?} else {
    /*private SimplySwordsTweaksClient() {
    }
    *///?}

    static void init() {
        SLibConfigScreens.register(SimplySwordsTweaks.MOD_ID, () -> SimplySwordsTweaksConfigScreen::create);
    }
}
