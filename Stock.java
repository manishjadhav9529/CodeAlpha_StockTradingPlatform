package com.manish;


public class Stock {

    private String symbol;
    private String companyName;
    private double price;

    // Constructor
    public Stock(String symbol, String companyName, double price) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
    }

    // Getter methods
    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    // Update stock price
    public void updatePrice(double newPrice) {
        price = newPrice;
    }

    // Display stock details
    public void displayStock() {
        System.out.println("Symbol: " + symbol);
        System.out.println("Company: " + companyName);
        System.out.println("Price: Rs. " + price);
        System.out.println("-------------------------");
    }
}

