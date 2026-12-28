package com.CafeOrderDesk;

public class BillOperators {
  public static void main(String[] args) {
    int cups = 3;
    int pricePerCup = 180;
    int subtotal = cups * pricePerCup;
    int tax = subtotal * 5 / 100;
    int total = subtotal + tax;

    System.out.println("Total with 5% tax: " + total);

    int friends = 4;
    System.out.println("Each friend pays: " + (total / friends));
    System.out.println("Remainder: " + (total % friends));

    boolean isMember = false;
    boolean isBirthday = true;
    System.out.println("Discount applies: " + (total > 500 && isMember || isBirthday));
  }
}
