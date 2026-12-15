// import java.util.*;

// public class User {
//     private String name;
//     private double balance;
//     private Portfolio portfolio = new Portfolio();
//     private List<Transaction> transactions = new ArrayList<>();
//     private List<Double> valueHistory = new ArrayList<>();

//     public User(String name, double balance) {
//         this.name = name;
//         this.balance = balance;
//     }

//     public void buy(Stock stock, int qty) {
//         double cost = stock.getPrice() * qty;
//         if (qty <= 0) {
//             System.out.println("Quantity galat hai.");
//             return;
//         }
//         if (cost > balance) {
//             System.out.println("Balance kam hai!");
//             return;
//         }
//         balance -= cost;
//         portfolio.addStock(stock.getSymbol(), qty, stock.getPrice());
//         transactions.add(new Transaction("BUY", stock.getSymbol(), qty, stock.getPrice()));
//         System.out.println("Kharid liya: " + qty + " x " + stock.getSymbol());
//     }

//     public void sell(Stock stock, int qty) {
//         if (qty <= 0) {
//             System.out.println("Quantity galat hai.");
//             return;
//         }
//         if (!portfolio.removeStock(stock.getSymbol(), qty)) {
//             System.out.println("Itne shares aapke paas nahi hain!");
//             return;
//         }
//         balance += stock.getPrice() * qty;
//         transactions.add(new Transaction("SELL", stock.getSymbol(), qty, stock.getPrice()));
//         System.out.println("Bech diya: " + qty + " x " + stock.getSymbol());
//     }

//     public double getTotalValue(Market market) {
//         return balance + portfolio.getStocksValue(market);
//     }

//     public void recordValue(Market market) {
//         valueHistory.add(getTotalValue(market));
//     }

//     public void showHistory() {
//         System.out.println("\n--- PERFORMANCE OVER TIME ---");
//         for (int i = 0; i < valueHistory.size(); i++) {
//             System.out.printf("Day %d: Rs. %.2f%n", i + 1, valueHistory.get(i));
//         }
//     }

//     public void showTransactions() {
//         System.out.println("\n--- TRANSACTIONS ---");
//         if (transactions.isEmpty())
//             System.out.println("Koi transaction nahi.");
//         for (Transaction t : transactions)
//             System.out.println(t);
//     }

//     public String getName() {
//         return name;
//     }

//     public double getBalance() {
//         return balance;
//     }

//     public void setBalance(double b) {
//         this.balance = b;
//     }

//     public Portfolio getPortfolio() {
//         return portfolio;
//     }

//     public List<Transaction> getTransactions() {
//         return transactions;
//     }

//     public List<Double> getValueHistory() {
//         return valueHistory;
//     }
// }
import java.util.*;

public class User {
    private String name;
    private double balance;
    private Portfolio portfolio = new Portfolio();
    private List<Transaction> transactions = new ArrayList<>();
    private List<Double> valueHistory = new ArrayList<>();

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void buy(Stock stock, int qty) {
        if (qty <= 0) {
            System.out.println("The quantity is incorrect..");
            return;
        }
        double cost = stock.getPrice() * qty;
        if (cost > balance) {
            System.out.println("low Balance !");
            return;
        }
        balance -= cost;
        portfolio.addStock(stock.getSymbol(), qty, stock.getPrice());
        transactions.add(new Transaction("BUY", stock.getSymbol(), qty, stock.getPrice()));
        System.out.println("Buy now: " + qty + " x " + stock.getSymbol());
    }

    public void sell(Stock stock, int qty) {
        if (qty <= 0) {
            System.out.println("The quantity is incorrect.");
            return;
        }
        if (!portfolio.removeStock(stock.getSymbol(), qty)) {
            System.out.println("You do not have that many shares!");
            return;
        }
        balance += stock.getPrice() * qty;
        transactions.add(new Transaction("SELL", stock.getSymbol(), qty, stock.getPrice()));
        System.out.println("Bech diya: " + qty + " x " + stock.getSymbol());
    }

    public double getTotalValue(Market market) {
        return balance + portfolio.getStocksValue(market);
    }

    public void recordValue(Market market) {
        valueHistory.add(getTotalValue(market));
    }

    public void showHistory() {
        System.out.println("\n--- PERFORMANCE OVER TIME ---");
        for (int i = 0; i < valueHistory.size(); i++) {
            System.out.printf("Day %d: Rs. %.2f%n", i + 1, valueHistory.get(i));
        }
    }

    public void showTransactions() {
        System.out.println("\n--- TRANSACTIONS ---");
        if (transactions.isEmpty())
            System.out.println("No transaction.");
        for (Transaction t : transactions)
            System.out.println(t);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double b) {
        this.balance = b;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public List<Double> getValueHistory() {
        return valueHistory;
    }
}