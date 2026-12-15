import java.util.*;

public class Market {
    private List<Stock> stocks = new ArrayList<>();
    private Random random = new Random();

    public Market() {
        stocks.add(new Stock("TCS", "Tata Consultancy", 3800));
        stocks.add(new Stock("INFY", "Infosys", 1500));
        stocks.add(new Stock("RELI", "Reliance", 2900));
        stocks.add(new Stock("HDFC", "HDFC Bank", 1650));
        stocks.add(new Stock("ITC", "ITC Ltd", 450));
    }

    public void displayMarket() {
        System.out.println("\n--- MARKET ---");
        System.out.printf("%-8s %-20s %10s%n", "Symbol", "Name", "Price");
        for (Stock s : stocks) {
            System.out.printf("%-8s %-20s %10.2f%n", s.getSymbol(), s.getName(), s.getPrice());
        }
    }

    public Stock findStock(String symbol) {
        for (Stock s : stocks) {
            if (s.getSymbol().equalsIgnoreCase(symbol))
                return s;
        }
        return null;
    }

    // Every stock price changes by -5% to +5%
    public void simulateDay() {
        for (Stock s : stocks) {
            double change = (random.nextDouble() * 10 - 5) / 100;
            s.setPrice(s.getPrice() * (1 + change));
        }
    }

    public List<Stock> getStocks() {
        return stocks;
    }
}