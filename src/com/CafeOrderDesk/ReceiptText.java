package com.CafeOrderDesk;

public class ReceiptText {
  public static void main(String[] args) {
    String itemName = "Latte";
    int cups = 2;

    System.out.println(itemName + " x " + cups);
    System.out.println("Total: " + 2 + 3);
    System.out.println("Total: " + (2 + 3));

    int combinedCups = cups + Integer.parseInt("3");
    System.out.println("Cups after adding parsed 3: " + combinedCups);

    String receipt = """
        Cafe Receipt
        Latte x 2
        Thank you!
        """;
    System.out.print(receipt);
  }
}
