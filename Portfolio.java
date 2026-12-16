import java.util.*;

public class Portfolio {
    private Map<String, Integer> holdings = new HashMap<>();
    private Map<String, Double> avgBuyPrice = new HashMap<>();

    public void addStock(String symbol, int qty, double price) {
        int oldQty = holdings.getOrDefault(symbol, 0);
        double oldAvg = avgBuyPrice.getOrDefault(symbol, 0.0);
        double newAvg = ((oldQty * oldAvg) + (qty * price)) / (oldQty + qty);
        holdings.put(symbol, oldQty + qty);
        avgBuyPrice.put(symbol, newAvg);
    }

    public boolean removeStock(String symbol, int qty) {
        int oldQty = holdings.getOrDefault(symbol, 0);
        if (oldQty < qty)
            return false;
        if (oldQty == qty) {
            holdings.remove(symbol);
            avgBuyPrice.remove(symbol);
        } else {
            holdings.put(symbol, oldQty - qty);
        }
        return true;
    }

    public double getStocksValue(Market market) {
        double total = 0;
        for (String symbol : holdings.keySet()) {
            total += holdings.get(symbol) * market.findStock(symbol).getPrice();
        }
        return total;
    }

    public void display(Market market) {
        System.out.println("\n--- PORTFOLIO ---");
        if (holdings.isEmpty()) {
            System.out.println("There is no stock..");
            return;
        }
        System.out.printf("%-8s %5s %10s %10s %12s%n", "Symbol", "Qty", "AvgBuy", "Current", "P/L");
        for (String symbol : holdings.keySet()) {
            int qty = holdings.get(symbol);
            double avg = avgBuyPrice.get(symbol);
            double cur = market.findStock(symbol).getPrice();
            double pl = (cur - avg) * qty;
            System.out.printf("%-8s %5d %10.2f %10.2f %12.2f%n", symbol, qty, avg, cur, pl);
        }
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }

    public Map<String, Double> getAvgBuyPrice() {
        return avgBuyPrice;
    }
}