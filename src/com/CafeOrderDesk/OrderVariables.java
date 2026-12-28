package com.CafeOrderDesk;

public class OrderVariables {
  public static void main(String[] args) {
    String itemName = "Cappaccino";
    int quantity = 2;
    double pricePerCup = 180.0;
    boolean isTakeaway = true;

    System.out.println("Item: " + itemName + ", Quantity: " + quantity);

    quantity = 3;
    System.out.println("Item: " + itemName + ", Quantity: " + quantity);

    System.out.println("Price per cup: " + pricePerCup);
    System.out.println("Takeaway: " + isTakeaway);
  }
}
