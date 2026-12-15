// import java.io.*;
// import java.util.*;

// public class FileManager {
//     private static final String FILE = "data.txt";

//     public static void save(User user) {
//         try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
//             pw.println("BALANCE," + user.getBalance());
//             for (String sym : user.getPortfolio().getHoldings().keySet()) {
//                 pw.println("HOLD," + sym + "," + user.getPortfolio().getHoldings().get(sym)
//                         + "," + user.getPortfolio().getAvgBuyPrice().get(sym));
//             }
//             for (double v : user.getValueHistory())
//                 pw.println("HIST," + v);
//         } catch (IOException e) {
//             System.out.println("Save error: " + e.getMessage());
//         }
//     }

//     public static void load(User user) {
//         File f = new File(FILE);
//         if (!f.exists())
//             return;
//         try (BufferedReader br = new BufferedReader(new FileReader(f))) {
//             String line;
//             user.getValueHistory().clear();
//             while ((line = br.readLine()) != null) {
//                 String[] p = line.split(",");
//                 switch (p[0]) {
//                     case "BALANCE" -> user.setBalance(Double.parseDouble(p[1]));
//                     case "HOLD" -> user.getPortfolio().addStock(p[1], Integer.parseInt(p[2]), Double.parseDouble(p[3]));
//                     case "HIST" -> user.getValueHistory().add(Double.parseDouble(p[1]));
//                 }
//             }
//         } catch (IOException e) {
//             System.out.println("Load error: " + e.getMessage());
//         }
//     }
// }
import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class FileManager {
    private static final String FILE = "data.txt";

    public static void save(User user) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            pw.println("NAME," + user.getName());
            pw.println("BALANCE," + user.getBalance());

            Portfolio pf = user.getPortfolio();
            for (String sym : pf.getHoldings().keySet()) {
                pw.println("HOLD," + sym + "," + pf.getHoldings().get(sym)
                        + "," + pf.getAvgBuyPrice().get(sym));
            }

            for (Transaction t : user.getTransactions()) {
                pw.println("TXN," + t.getTime() + "," + t.getType() + ","
                        + t.getSymbol() + "," + t.getQuantity() + "," + t.getPrice());
            }

            for (double v : user.getValueHistory()) {
                pw.println("HIST," + v);
            }
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    public static void load(User user) {
        File f = new File(FILE);
        if (!f.exists())
            return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            user.getValueHistory().clear();
            user.getTransactions().clear();

            while ((line = br.readLine()) != null) {
                if (line.isBlank())
                    continue;
                try {
                    String[] p = line.split(",");
                    switch (p[0]) {
                        case "NAME" -> user.setName(line.substring(5)); // naam mein comma ho to bhi chalega
                        case "BALANCE" -> user.setBalance(Double.parseDouble(p[1]));
                        case "HOLD" -> user.getPortfolio().addStock(
                                p[1], Integer.parseInt(p[2]), Double.parseDouble(p[3]));
                        case "TXN" -> user.getTransactions().add(new Transaction(
                                p[2], p[3], Integer.parseInt(p[4]), Double.parseDouble(p[5]),
                                LocalDateTime.parse(p[1])));
                        case "HIST" -> user.getValueHistory().add(Double.parseDouble(p[1]));
                        default -> {
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Skipped a bad line: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Load error: " + e.getMessage());
        }
    }
}