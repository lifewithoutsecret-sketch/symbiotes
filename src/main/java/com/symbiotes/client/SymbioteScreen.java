package com.symbiotes.client;

import com.symbiotes.common.Network;
import com.symbiotes.common.SymbioteData;
import com.symbiotes.core.Progress;
import com.symbiotes.core.Skill;
import com.symbiotes.core.SymbioteType;
import com.symbiotes.core.Task;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SymbioteScreen extends Screen {
    private static final int WIDTH = 420;
    private static final int HEIGHT = 236;
    private boolean showTasks;
    private int seenVersion;
    private int left;
    private int top;

    public SymbioteScreen() {
        super(Component.translatable("screen.symbiotes.title"));
    }

    private SymbioteData data() {
        return new SymbioteData(ClientData.data);
    }

    @Override
    protected void init() {
        seenVersion = ClientData.version;
        left = (width - WIDTH) / 2;
        top = (height - HEIGHT) / 2;

        addRenderableWidget(Button.builder(Component.translatable("screen.symbiotes.skills"), b -> open(false))
                .bounds(left + 8, top + 22, 100, 18).build()).active = showTasks;
        addRenderableWidget(Button.builder(Component.translatable("screen.symbiotes.tasks"), b -> open(true))
                .bounds(left + 112, top + 22, 100, 18).build()).active = !showTasks;
        addRenderableWidget(Button.builder(Component.translatable("screen.symbiotes.release"), b -> {
                    Network.send(Network.Action.RELEASE);
                    onClose();
                })
                .tooltip(Tooltip.create(Component.translatable("screen.symbiotes.release.hint")))
                .bounds(left + 332, top + 22, 80, 18).build());

        SymbioteType type = data().type();
        if (type == null || showTasks) return;
        Progress progress = data().load(type);
        int index = 0;
        for (Skill skill : type.skills()) {
            int x = column(index);
            int y = row(index++);
            int level = data().level(skill.id());
            boolean max = level >= skill.maxLevel();
            Component label = max ? Component.translatable("screen.symbiotes.max") : Component.literal("+ " + (level + 1));
            Button button = Button.builder(label, b -> Network.upgrade(skill.id()))
                    .tooltip(Tooltip.create(Component.translatable("skill.symbiotes." + skill.id() + ".desc")))
                    .bounds(x + 162, y, 40, 20).build();
            button.active = !max && progress.points >= level + 1;
            addRenderableWidget(button);
        }
    }

    private int column(int index) {
        return left + 8 + index / 5 * 206;
    }

    private int row(int index) {
        return top + 56 + index % 5 * 34;
    }

    private void open(boolean tasks) {
        showTasks = tasks;
        rebuildWidgets();
    }

    @Override
    public void tick() {
        if (data().type() == null) onClose();
        else if (seenVersion != ClientData.version) rebuildWidgets();
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g);
        g.fill(left, top, left + WIDTH, top + HEIGHT, 0xF006090D);
        g.fill(left + 2, top + 2, left + WIDTH - 2, top + 5, 0xFFB3122F);
        g.fill(left + 2, top + HEIGHT - 5, left + WIDTH - 2, top + HEIGHT - 2, 0xFF202B3A);
        g.renderOutline(left, top, WIDTH, HEIGHT, 0xFF5C7890);
        super.render(g, mouseX, mouseY, partialTick);

        SymbioteData data = data();
        SymbioteType type = data.type();
        if (type == null) return;
        Progress progress = data.load(type);

        g.drawString(font, Component.translatable("symbiote.symbiotes." + type.id()), left + 8, top + 8, 0xFFFFFF);
        Component points = data.creative()
                ? Component.translatable("screen.symbiotes.perfect")
                : Component.translatable("screen.symbiotes.points", progress.points);
        g.drawString(font, points, left + WIDTH - 8 - font.width(points), top + 8, 0xD8A8FF);

        if (showTasks) drawTasks(g, data, type, progress);
        else drawSkills(g, data, type);
    }

    private void drawSkills(GuiGraphics g, SymbioteData data, SymbioteType type) {
        int index = 0;
        for (Skill skill : type.skills()) {
            int x = column(index);
            int y = row(index++);
            int level = data.level(skill.id());
            g.drawString(font, Component.translatable("skill.symbiotes." + skill.id()), x + 2, y + 1, 0xFFFFFF);
            for (int i = 0; i < skill.maxLevel(); i++) {
                int pip = x + 2 + i * 30;
                g.fill(pip, y + 12, pip + 26, y + 18, i < level ? 0xFFB06CFF : 0xFF3A3442);
            }
        }
    }

    private void drawTasks(GuiGraphics g, SymbioteData data, SymbioteType type, Progress progress) {
        if (data.creative()) {
            g.drawCenteredString(font, Component.translatable("screen.symbiotes.no_tasks"),
                    left + WIDTH / 2, top + 110, 0xAAAAAA);
            return;
        }
        int x = left + 8;
        int y = top + 48;
        int tier = 0;
        for (Task task : type.tasks()) {
            boolean unlocked = progress.isUnlocked(type, task.tier());
            if (task.tier() != tier) {
                tier = task.tier();
                if (tier == 3) { // ступени 3 и 4 — во второй колонке
                    x = left + 214;
                    y = top + 48;
                }
                String key = unlocked ? "screen.symbiotes.tier" : "screen.symbiotes.tier_locked";
                g.drawString(font, Component.translatable(key, tier), x, y, 0xD8A8FF);
                y += 11;
            }
            int color = progress.isComplete(task) ? 0x66DD66 : unlocked ? 0xFFFFFF : 0x666666;
            g.drawString(font, Component.translatable("task.symbiotes." + task.id()), x + 4, y, color);
            String count = (int) progress.done(task) + "/" + task.target() + "  +" + task.reward();
            g.drawString(font, count, x + 198 - font.width(count), y, color);
            y += 11;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
