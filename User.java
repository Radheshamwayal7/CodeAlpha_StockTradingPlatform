import java.util.ArrayList;
import java.util.HashMap;

public class User {

    private String name;
    private double balance;

    private HashMap<String, Integer> portfolio;
    private ArrayList<Transaction> transactions;
        private ArrayList<Double> performanceHistory;

    public User(String name, double balance) {

        this.name = name;
        this.balance = balance;

        portfolio = new HashMap<>();
        transactions = new ArrayList<>();
        performanceHistory = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public boolean buyStock(Stock stock, int quantity) {

        if (quantity <= 0) {
            return false;
        }

        double totalCost = stock.getPrice() * quantity;

        if (totalCost > balance) {
            return false;
        }

        balance -= totalCost;

        String symbol = stock.getSymbol();

        portfolio.put(
            symbol,
            portfolio.getOrDefault(symbol, 0) + quantity
        );

        transactions.add(
            new Transaction(
                "BUY",
                symbol,
                quantity,
                stock.getPrice()
            )
        );

        return true;
    }

    public boolean sellStock(Stock stock, int quantity) {

        if (quantity <= 0) {
            return false;
        }

        String symbol = stock.getSymbol();

        int ownedQuantity =
            portfolio.getOrDefault(symbol, 0);

        if (quantity > ownedQuantity) {
            return false;
        }

        double totalValue =
            stock.getPrice() * quantity;

        balance += totalValue;

        int remaining = ownedQuantity - quantity;

        if (remaining == 0) {
            portfolio.remove(symbol);
        } else {
            portfolio.put(symbol, remaining);
        }

        transactions.add(
            new Transaction(
                "SELL",
                symbol,
                quantity,
                stock.getPrice()
            )
        );

        return true;
    }

    public void displayPortfolio(
            ArrayList<Stock> stocks) {

        System.out.println("\n===== YOUR PORTFOLIO =====");

        if (portfolio.isEmpty()) {
            System.out.println("No stocks in portfolio.");
            return;
        }

        double portfolioValue = 0;

        System.out.printf(
            "%-10s %-15s %-15s%n",
            "Symbol",
            "Quantity",
            "Value"
        );

        for (Stock stock : stocks) {

            String symbol = stock.getSymbol();

            if (portfolio.containsKey(symbol)) {

                int quantity = portfolio.get(symbol);

                double value =
                    quantity * stock.getPrice();

                portfolioValue += value;

                System.out.printf(
                    "%-10s %-15d Rs.%.2f%n",
                    symbol,
                    quantity,
                    value
                );
            }
        }

        System.out.println(
            "\nPortfolio Value: Rs." +
            String.format("%.2f", portfolioValue)
        );

        System.out.println(
            "Available Balance: Rs." +
            String.format("%.2f", balance)
        );

        System.out.println(
            "Total Account Value: Rs." +
            String.format(
                "%.2f",
                balance + portfolioValue
            )
        );
    }

    public void displayTransactions() {

        System.out.println(
            "\n===== TRANSACTION HISTORY ====="
        );

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        System.out.printf(
            "%-8s %-10s %-10s %-12s %-12s%n",
            "Type",
            "Symbol",
            "Quantity",
            "Price",
            "Total"
        );

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }
    public void recordPerformance(ArrayList<Stock> stocks) {

    double portfolioValue = 0;

    for (Stock stock : stocks) {

        String symbol = stock.getSymbol();

        if (portfolio.containsKey(symbol)) {

            int quantity = portfolio.get(symbol);

            portfolioValue +=
                quantity * stock.getPrice();
        }
    }

    double totalAccountValue =
        balance + portfolioValue;

    performanceHistory.add(totalAccountValue);
}

public void displayPerformanceHistory() {

        System.out.println(
            "\n===== PORTFOLIO PERFORMANCE HISTORY ====="
        );

        if (performanceHistory.isEmpty()) {

            System.out.println(
                "No performance data recorded yet."
            );

            return;
        }

        for (int i = 0; i < performanceHistory.size(); i++) {

            System.out.println(
                "Record " + (i + 1) +
                ": Rs." +
                String.format(
                    "%.2f",
                    performanceHistory.get(i)
                )
            );
        }
    }
}

