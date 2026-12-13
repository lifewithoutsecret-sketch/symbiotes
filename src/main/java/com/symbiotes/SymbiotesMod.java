package com.symbiotes;

import com.symbiotes.common.ModItems;
import com.symbiotes.common.Network;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SymbiotesMod.ID)
public class SymbiotesMod {
    public static final String ID = "symbiotes";

    public SymbiotesMod() {
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        ModItems.TABS.register(bus);
        Network.register();
    }
}
