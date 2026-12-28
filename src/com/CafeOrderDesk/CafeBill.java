package com.CafeOrderDesk;

public class CafeBill {
  public static void main(String[] args) {
    String header = """
        ===== CAFE BILL =====
        """;
    String customer = "Riya";
    int cups = Integer.parseInt("3");
    int pricePerCup = 180;
    double subtotal = cups * pricePerCup;
    double tax = subtotal * 0.05;
    int total = (int) (subtotal + tax);

    System.out.print(header);
    System.out.println("Customer: " + customer);
    System.out.println("Cups: " + cups);
    System.out.println("Price per cup: " + pricePerCup);
    System.out.println("Subtotal: " + subtotal);
    System.out.println("Tax (5%): " + tax);
    System.out.println("Total: " + total);

    int friends = 2;
    System.out.println("Each friend pays: " + (total / friends));
    System.out.println("Remainder: " + (total % friends));
  }
}
