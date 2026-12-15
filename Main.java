import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Market market = new Market();

        System.out.print("Enter for Name: ");
        User user = new User(sc.nextLine(), 100000);
        user.recordValue(market); // Day 1 starting value

        while (true) {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.printf("User: %s | Cash: Rs. %.2f%n", user.getName(), user.getBalance());
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Simulate Next Day");
            System.out.println("7. Performance History");
            System.out.println("8. Exit");
            System.out.print("Choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a Number!");
                continue;
            }

            switch (choice) {
                case 1 -> market.displayMarket();
                case 2, 3 -> {
                    market.displayMarket();
                    System.out.print("Stock symbol: ");
                    Stock s = market.findStock(sc.nextLine());
                    if (s == null) {
                        System.out.println("Stock are not avalable.");
                        break;
                    }
                    System.out.print("Quantity: ");
                    int qty = Integer.parseInt(sc.nextLine());
                    if (choice == 2)
                        user.buy(s, qty);
                    else
                        user.sell(s, qty);
                }
                case 4 -> {
                    user.getPortfolio().display(market);
                    System.out.printf("Total Value (cash + stocks): Rs. %.2f%n", user.getTotalValue(market));
                }
                case 5 -> user.showTransactions();
                case 6 -> {
                    market.simulateDay();
                    user.recordValue(market);
                    System.out.println("New day's start now ! Prices are update.");
                }
                case 7 -> user.showHistory();
                case 8 -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Wrong choice.");
            }
        }
    }
}