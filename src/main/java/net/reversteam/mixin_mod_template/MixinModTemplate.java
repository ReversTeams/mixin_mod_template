package net.reversteam.mixin_mod_template;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(MixinModTemplate.MODID)
public class MixinModTemplate {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "mixin_mod_template";

    public MixinModTemplate(FMLJavaModLoadingContext context) {

    }
}
