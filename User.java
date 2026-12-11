package com.manish;


import java.util.ArrayList;

public class User 
{

    private String username;
    private double balance;

    private ArrayList<Stock> portfolio;
    private ArrayList<Integer> quantities;
    private ArrayList<Transaction> transactions;

    public User(String username, double balance) 
    {

        this.username = username;
        this.balance = balance;

        portfolio = new ArrayList<>();
        quantities = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public String getUsername() 
    {
        return username;
    }

    public double getBalance() 
    {
        return balance;
    }

    public void buyStock(Stock stock, int quantity) 
    {

        if (quantity <= 0) 
        {
            System.out.println("Invalid quantity!");
            return;
        }

        double cost = stock.getPrice() * quantity;

        if (balance >= cost) 
        {

            balance -= cost;

            int index = portfolio.indexOf(stock);

            if (index != -1) 
            {
                quantities.set(index,
                    quantities.get(index) + quantity);
            } 
            else 
            {
                portfolio.add(stock);
                quantities.add(quantity);
            }

            transactions.add(new Transaction(stock.getSymbol(), "BUY",quantity, stock.getPrice()));

            System.out.println("Stock purchased successfully!");

        } 
        else 
        {
            System.out.println("Insufficient balance!");
        }
    }

    
    public void sellStock(Stock stock, int quantity) 
    {

        int index = portfolio.indexOf(stock);

        if (quantity <= 0 || index == -1 ||quantities.get(index) < quantity) 
        {

            System.out.println("Invalid quantity or insufficient stocks!");
            return;
        }

        double amount = stock.getPrice() * quantity;

        balance += amount;

        quantities.set(index,
            quantities.get(index) - quantity);

        if (quantities.get(index) == 0) {portfolio.remove(index);quantities.remove(index);}transactions.add(new Transaction(stock.getSymbol(), "SELL", quantity, stock.getPrice()));

        System.out.println("Stock sold successfully!");
    }


    public void displayPortfolio() 
    {

        System.out.println("\n===== MY PORTFOLIO =====");

        if (portfolio.isEmpty()) {
            System.out.println("No stocks purchased.");
        }

        for (int i = 0; i < portfolio.size(); i++) 
        {

            System.out.println(
                portfolio.get(i).getSymbol()
                + " | Quantity: " + quantities.get(i)
                + " | Price: Rs. " + portfolio.get(i).getPrice());
        }

        System.out.println("Available Balance: Rs. " + balance);
    }

    public void displayTransactions() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction t : transactions) 
        {
            t.displayTransaction();
        }
    }
}

