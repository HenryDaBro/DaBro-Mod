package net.dabro.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public final class DaBroScreen extends Screen {
    private TextFieldWidget valueField;
    private int tab = 0;
    private boolean german = false;

    public DaBroScreen() { super(Text.literal("DaBro Client")); }

    @Override
    protected void init() {
        int left = width / 2 - 150;
        addDrawableChild(ButtonWidget.builder(Text.literal(tab == 0 ? "Auction Assistant" : "← Auction"), b -> { tab = 0; clearAndInit(); })
            .dimensions(left, 48, 145, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Settings"), b -> { tab = 1; clearAndInit(); })
            .dimensions(left + 155, 48, 145, 22).build());
        if (tab == 0) {
            addDrawableChild(ButtonWidget.builder(Text.literal("Pick Item (select in inventory)"), b -> {
                if (client != null && client.player != null) DaBroClient.AUCTION.selectedItem = client.player.getMainHandStack().getName().getString();
            }).dimensions(left, 85, 300, 22).build());
            valueField = new TextFieldWidget(textRenderer, left, 116, 145, 20, Text.literal("Estimated Value"));
            valueField.setPlaceholder(Text.literal("Estimated value"));
            valueField.setText(DaBroClient.AUCTION.estimatedValue);
            addDrawableChild(valueField);
            addDrawableChild(ButtonWidget.builder(Text.literal("Duration: " + DaBroClient.AUCTION.durationMinutes + " min"), b -> {
                DaBroClient.AUCTION.durationMinutes = DaBroClient.AUCTION.durationMinutes == 5 ? 1 : DaBroClient.AUCTION.durationMinutes + 1;
                clearAndInit();
            }).dimensions(left + 155, 116, 145, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Stack Money: " + (DaBroClient.AUCTION.stackMoney ? "ON" : "OFF")), b -> {
                DaBroClient.AUCTION.stackMoney = !DaBroClient.AUCTION.stackMoney; clearAndInit();
            }).dimensions(left, 145, 145, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Anti-Snipe: " + (DaBroClient.AUCTION.antiSnipe ? "ON" : "OFF")), b -> {
                DaBroClient.AUCTION.antiSnipe = !DaBroClient.AUCTION.antiSnipe; clearAndInit();
            }).dimensions(left + 155, 145, 145, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Start Auction"), b -> {
                DaBroClient.AUCTION.estimatedValue = valueField.getText();
            }).dimensions(left, 178, 300, 24).build());
        } else {
            addDrawableChild(ButtonWidget.builder(Text.literal("Language: " + (german ? "Deutsch" : "English")), b -> { german = !german; clearAndInit(); })
                .dimensions(left, 90, 300, 22).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Theme: Blue"), b -> {}).dimensions(left, 120, 300, 22).build());
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.fill(width / 2 - 170, 25, width / 2 + 170, height - 25, 0xEE101B31);
        context.fill(width / 2 - 170, 25, width / 2 + 170, 28, 0xFF168BFF);
        context.drawCenteredTextWithShadow(textRenderer, "DaBro Client", width / 2, 12, 0xFF55BFFF);
        context.drawTextWithShadow(textRenderer, "DaBro Mod", width / 2 + 100, 34, 0xFF8CCBFF);
        context.drawTextWithShadow(textRenderer, "Selected item: " + DaBroClient.AUCTION.selectedItem, width / 2 - 150, 215, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, "Highest bidder: " + DaBroClient.AUCTION.highestBidder(), width / 2 - 150, 230, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, "Highest bid: " + DaBroClient.AUCTION.highestBid(), width / 2 - 150, 245, 0xFF7EDCFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() { if (valueField != null && tab == 0) DaBroClient.AUCTION.estimatedValue = valueField.getText(); super.close(); }
    @Override public boolean shouldPause() { return false; }
}
