package com.manish;


import java.time.LocalDateTime;

public class Transaction 
{

    private String stockName;
    private String transactionType;
    private int quantity;
    private double price;
    private LocalDateTime date;

    
    public Transaction(String stockName, String transactionType,int quantity, double price) 
    {

        this.stockName = stockName;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.price = price;
        this.date = LocalDateTime.now();
    }

   
    public void displayTransaction() 
    {

        System.out.println("Stock: " + stockName);
        System.out.println("Type: " + transactionType);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: Rs. " + price);
        System.out.println("Date: " + date);
        System.out.println("-------------------------");
    }
}

