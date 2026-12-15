// import java.time.LocalDateTime;

// public class Transaction {
//     private String type; // BUY ya SELL
//     private String symbol;
//     private int quantity;
//     private double price;
//     private LocalDateTime time;

//     public Transaction(String type, String symbol, int quantity, double price) {
//         this.type = type;
//         this.symbol = symbol;
//         this.quantity = quantity;
//         this.price = price;
//         this.time = LocalDateTime.now();
//     }

//     public String getType() {
//         return type;
//     }

//     public String getSymbol() {
//         return symbol;
//     }

//     public int getQuantity() {
//         return quantity;
//     }

//     public double getPrice() {
//         return price;
//     }

//     @Override
//     public String toString() {
//         return time.toString().substring(0, 19) + " | " + type + " | " + symbol
//                 + " | qty: " + quantity + " | price: " + String.format("%.2f", price);
//     }
// }
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private String type; // BUY ya SELL
    private String symbol;
    private int quantity;
    private double price;
    private LocalDateTime time;

    // While placing a new trade (current time)
    public Transaction(String type, String symbol, int quantity, double price) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.time = LocalDateTime.now();
    }

    // While loading from a file (back to the old days)
    public Transaction(String type, String symbol, int quantity, double price, LocalDateTime time) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.time = time;
    }

    public String getType() {
        return type;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public LocalDateTime getTime() {
        return time;
    }

    @Override
    public String toString() {
        return time.format(FMT) + " | " + type + " | " + symbol
                + " | qty: " + quantity + " | price: " + String.format("%.2f", price);
    }
}