package com.manish;


import java.util.ArrayList;
import java.util.Scanner;

public class StockTradingPlatform 
{

    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();

        // Sample market stocks
        market.add(new Stock("TCS", "Tata Consultancy Services", 3500));
        market.add(new Stock("INFY", "Infosys", 1800));
        market.add(new Stock("WIPRO", "Wipro", 500));
        market.add(new Stock("RELIANCE", "Reliance Industries", 2900));
        market.add(new Stock("HDFC", "HDFC Bank", 1700));

        User user = new User("Manish", 50000);

        int choice;

        do {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. Display Market Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Check Balance");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) 
            {

                case 1:
                    System.out.println("\n===== MARKET STOCKS =====");

                    for (Stock stock : market) 
                    {
                        stock.displayStock();
                    }
                    break;

                case 2:
                    System.out.print("Enter stock symbol to buy: ");
                    String buySymbol = sc.next().toUpperCase();

                    Stock buyStock = findStock(market, buySymbol);

                    if (buyStock != null) 
                    {

                        System.out.print("Enter quantity: ");
                        int quantity = sc.nextInt();

                        user.buyStock(buyStock, quantity);

                    } 
                    else 
                    {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter stock symbol to sell: ");
                    String sellSymbol = sc.next().toUpperCase();

                    Stock sellStock = findStock(market, sellSymbol);

                    if (sellStock != null) 
                    {

                        System.out.print("Enter quantity: ");
                        int quantity = sc.nextInt();

                        user.sellStock(sellStock, quantity);

                    } 
                    else 
                    {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 4:
                    user.displayPortfolio();
                    break;

                case 5:
                    user.displayTransactions();
                    break;

                case 6:
                    System.out.println(
                        "Available Balance: Rs. " + user.getBalance());
                    break;

                case 7:
                    System.out.println("Thank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }

    // Find stock by symbol
    public static Stock findStock(ArrayList<Stock> market, String symbol)
    {

        for (Stock stock : market) 
        {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) 
            {
                return stock;
            }
        }

        return null;
    }
}

