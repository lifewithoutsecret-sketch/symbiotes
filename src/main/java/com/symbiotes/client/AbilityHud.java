package com.symbiotes.client;

import com.symbiotes.common.SymbioteData;
import com.symbiotes.core.Skill;
import com.symbiotes.core.SymbioteType;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.gui.overlay.ForgeGui;

import java.util.Map;

/** Список открытых способностей в левом верхнем углу: клавиша и перезарядка. */
public final class AbilityHud {
    public static void render(ForgeGui gui, GuiGraphics g, float partialTick, int width, int height) {
        Minecraft mc = Minecraft.getInstance();
        SymbioteData data = new SymbioteData(ClientData.data);
        SymbioteType type = data.type();
        if (mc.options.hideGui || mc.options.renderDebug || type == null || !data.suit()) return;
        Map<String, KeyMapping> keys = Map.of(
                "tendrils", ClientSetup.TENDRIL, "roar", ClientSetup.ROAR, "slam", ClientSetup.SLAM,
                "spikes", ClientSetup.SPIKES, "charge", ClientSetup.CHARGE, "shield", ClientSetup.SHIELD,
                "devour", ClientSetup.DEVOUR, "weapon", ClientSetup.MORPH);
        Font font = mc.font;
        int y = 6;
        for (Skill skill : type.skills()) {
            KeyMapping key = keys.get(skill.id());
            if (key == null || data.level(skill.id()) == 0) continue;
            long left = ClientData.COOLDOWNS.getOrDefault(skill.id(), 0L) - System.currentTimeMillis();
            Component text = Component.literal("[").append(key.getTranslatedKeyMessage()).append("] ")
                    .append(Component.translatable("skill.symbiotes." + skill.id()))
                    .append(left > 0 ? " " + (left + 999) / 1000 : "");
            g.fill(4, y - 2, 10 + font.width(text), y + 10, 0x80000000);
            g.drawString(font, text, 7, y, left > 0 ? 0x808080 : 0xFFFFFF);
            y += 13;
        }
        // Шкала голода симбиота.
        int hunger = data.hunger();
        Component label = Component.translatable("screen.symbiotes.hunger", hunger);
        g.fill(4, y - 2, 110, y + 17, 0x80000000);
        g.drawString(font, label, 7, y, hunger > 25 ? 0xD8A8FF : 0xFF5555);
        g.fill(7, y + 11, 107, y + 14, 0xFF3A3442);
        g.fill(7, y + 11, 7 + hunger, y + 14, hunger > 25 ? 0xFFB06CFF : 0xFFCC2233);
    }

    private AbilityHud() {
    }
}
