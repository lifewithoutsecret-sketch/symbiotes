package com.symbiotes.common;

import com.symbiotes.SymbiotesMod;
import com.symbiotes.core.SymbioteType;
import com.symbiotes.core.SymbioteTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SymbiotesMod.ID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SymbiotesMod.ID);

    public static final List<RegistryObject<Item>> FLASKS = new ArrayList<>();
    private static final Map<String, RegistryObject<Item>> SURVIVAL = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> CREATIVE = new LinkedHashMap<>();

    static {
        for (SymbioteType type : SymbioteTypes.ALL) {
            SURVIVAL.put(type.id(), flask(type, false));
            CREATIVE.put(type.id(), flask(type, true));
        }
        TABS.register("main", () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.symbiotes"))
                .icon(() -> new ItemStack(FLASKS.get(0).get()))
                .displayItems((params, output) -> FLASKS.forEach(f -> output.accept(f.get())))
                .build());
    }

    private static RegistryObject<Item> flask(SymbioteType type, boolean creative) {
        String name = type.id() + (creative ? "_flask_perfect" : "_flask");
        RegistryObject<Item> item = ITEMS.register(name, () -> new FlaskItem(type, creative));
        FLASKS.add(item);
        return item;
    }

    public static ItemStack flaskOf(SymbioteType type, boolean creative) {
        return new ItemStack((creative ? CREATIVE : SURVIVAL).get(type.id()).get());
    }

    private ModItems() {
    }
}
