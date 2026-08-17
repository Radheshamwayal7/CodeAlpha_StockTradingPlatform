import java.util.ArrayList;
import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> stocks = new ArrayList<>();

        // Market data
        stocks.add(
            new Stock("TCS", "Tata Consultancy", 3500)
        );

        stocks.add(
            new Stock("INFY", "Infosys", 1800)
        );

        stocks.add(
            new Stock("RELIANCE", "Reliance Industries", 2900)
        );

        stocks.add(
            new Stock("HDFC", "HDFC Bank", 1650)
        );

        stocks.add(
            new Stock("WIPRO", "Wipro", 550)
        );

        System.out.println(
            "===================================="
        );
        System.out.println(
            "       STOCK TRADING PLATFORM"
        );
        System.out.println(
            "===================================="
        );

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        User user = new User(name, 100000);

        int choice;

        do {

            System.out.println(
                "\n========== MAIN MENU =========="
            );

            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transaction History");
            System.out.println("6. View Balance");
            System.out.println("7. View Performance History");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayMarketData(stocks);
                    break;

                case 2:
                    buyStock(sc, user, stocks);
                    break;

                case 3:
                    sellStock(sc, user, stocks);
                    break;

                case 4:
                    user.displayPortfolio(stocks);
                    break;

                case 5:
                    user.displayTransactions();
                    break;

                case 6:
                    System.out.println(
                        "\nAvailable Balance: Rs." +
                        String.format(
                            "%.2f",
                            user.getBalance()
                        )
                    );
                    break;

                case 7:
                        user.recordPerformance(stocks);
                        user.displayPerformanceHistory();
                    break;

                case 8:
                    System.out.println(
                        "\nThank you for using Stock Trading Platform!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice!"
                    );
            }

        } while (choice != 8);

        sc.close();
    }

    // Display market data
    public static void displayMarketData(
            ArrayList<Stock> stocks) {

        System.out.println(
            "\n========== MARKET DATA =========="
        );

        System.out.printf(
            "%-10s %-20s %-10s%n",
            "Symbol",
            "Company",
            "Price"
        );

        System.out.println(
            "-------------------------------------------"
        );

        for (Stock stock : stocks) {
            stock.displayStock();
        }
    }

    // Find stock
    public static Stock findStock(
            ArrayList<Stock> stocks,
            String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }

    // Buy stock
    public static void buyStock(
            Scanner sc,
            User user,
            ArrayList<Stock> stocks) {

        displayMarketData(stocks);

        System.out.print(
            "\nEnter stock symbol to buy: "
        );

        String symbol = sc.next();

        Stock stock = findStock(stocks, symbol);

        if (stock == null) {
            System.out.println(
                "Stock not found!"
            );
            return;
        }

        System.out.print(
            "Enter quantity: "
        );

        int quantity = sc.nextInt();

        boolean success =
            user.buyStock(stock, quantity);

        if (success) {

            System.out.println(
                "\nStock purchased successfully!"
            );

            System.out.println(
                "Stock: " + stock.getSymbol()
            );

            System.out.println(
                "Quantity: " + quantity
            );

            System.out.println(
                "Total Cost: Rs." +
                String.format(
                    "%.2f",
                    stock.getPrice() * quantity
                )
            );

        } else {

            System.out.println(
                "\nUnable to purchase stock."
            );

            System.out.println(
                "Check your balance and quantity."
            );
        }
    }

    // Sell stock
    public static void sellStock(
            Scanner sc,
            User user,
            ArrayList<Stock> stocks) {

        displayMarketData(stocks);

        System.out.print(
            "\nEnter stock symbol to sell: "
        );

        String symbol = sc.next();

        Stock stock = findStock(stocks, symbol);

        if (stock == null) {

            System.out.println(
                "Stock not found!"
            );

            return;
        }

        System.out.print(
            "Enter quantity: "
        );

        int quantity = sc.nextInt();

        boolean success =
            user.sellStock(stock, quantity);

        if (success) {

            System.out.println(
                "\nStock sold successfully!"
            );

            System.out.println(
                "Stock: " + stock.getSymbol()
            );

            System.out.println(
                "Quantity: " + quantity
            );

            System.out.println(
                "Total Value: Rs." +
                String.format(
                    "%.2f",
                    stock.getPrice() * quantity
                )
            );

        } else {

            System.out.println(
                "\nUnable to sell stock."
            );

            System.out.println(
                "Check the quantity you own."
            );
        }
    }
}