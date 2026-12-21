package net.dabro.client;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AuctionState {
    public String selectedItem = "No item selected";
    public String estimatedValue = "0";
    public int durationMinutes = 3;
    public boolean stackMoney = true;
    public boolean antiSnipe = true;
    public final Map<String, Double> bids = new LinkedHashMap<>();

    public void recordPayment(String player, double amount) {
        if (player == null || player.isBlank() || amount <= 0) return;
        if (stackMoney) bids.merge(player, amount, Double::sum);
        else bids.put(player, amount);
    }

    public String highestBidder() {
        return bids.entrySet().stream().max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey).orElse("—");
    }

    public double highestBid() {
        return bids.values().stream().mapToDouble(Double::doubleValue).max().orElse(0);
    }

    public double profit() {
        try { return Double.parseDouble(estimatedValue.replace(",", "").replace("M", "")) - highestBid(); }
        catch (NumberFormatException ignored) { return 0; }
    }
}
