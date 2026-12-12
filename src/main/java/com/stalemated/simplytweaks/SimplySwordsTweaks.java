package com.stalemated.simplytweaks;

import com.stalemated.simplytweaks.config.SimplySwordsTweaksConfigRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? if fabric {
import net.fabricmc.api.ModInitializer;
//?} elif forge {
/*import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
*///?} elif neoforge {
/*import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
*///?}

//? if forge || neoforge {
/*@Mod(SimplySwordsTweaks.MOD_ID)
*///?}
public final class SimplySwordsTweaks //? if fabric
implements ModInitializer
{
    public static final String MOD_ID = "simply_swords_tweaks";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    //? if fabric {
    @Override
    public void onInitialize() {
        init();
    }
    //?} elif forge {
    /*public SimplySwordsTweaks() {
        init();
        if (FMLEnvironment.dist == Dist.CLIENT) SimplySwordsTweaksClient.init();
    }
    *///?} elif neoforge {
    /*public SimplySwordsTweaks(Dist dist) {
        init();
        if (dist == Dist.CLIENT) SimplySwordsTweaksClient.init();
    }
    *///?}

    private static void init() {
        SimplySwordsTweaksConfigRegistry.register();
    }
}
