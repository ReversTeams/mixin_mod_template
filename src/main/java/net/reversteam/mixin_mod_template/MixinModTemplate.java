package net.reversteam.mixin_mod_template;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(MixinModTemplate.MODID)
public class MixinModTemplate {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "mixin_mod_template";

    public MixinModTemplate(IEventBus modEventBus) {

    }
}