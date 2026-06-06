import java.util.Scanner;

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String stockName = "TCS";
        double stockPrice = 3500.0;
        int ownedStocks = 0;
        double balance = 100000.0;

        while (true) {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("Available Stock: " + stockName);
            System.out.println("Current Price: ₹" + stockPrice);
            System.out.println("Balance: ₹" + balance);
            System.out.println("Owned Stocks: " + ownedStocks);

            System.out.println("\n1. Buy Stock");
            System.out.println("2. Sell Stock");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter quantity to buy: ");
                    int buyQty = sc.nextInt();
                    double buyCost = buyQty * stockPrice;

                    if (buyCost <= balance) {
                        balance -= buyCost;
                        ownedStocks += buyQty;
                        System.out.println("Stock purchased successfully!");
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 2:
                    System.out.print("Enter quantity to sell: ");
                    int sellQty = sc.nextInt();

                    if (sellQty <= ownedStocks) {
                        balance += sellQty * stockPrice;
                        ownedStocks -= sellQty;
                        System.out.println("Stock sold successfully!");
                    } else {
                        System.out.println("Not enough stocks to sell!");
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using the Stock Trading Platform.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}