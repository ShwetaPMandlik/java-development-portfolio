package com.CafeOrderDesk;

public class MoneyCasting {
  public static void main(String[] args) {
    System.out.println("7 / 2 as int math: " + (7 / 2));
    System.out.println("(double) 7 / 2: " + ((double) 7 / 2));

    int roundedAmount = (int) 567.90;
    System.out.println("(int) 567.90: " + roundedAmount);

    byte smallValue = (byte) 130;
    System.out.println("(byte) 130: " + smallValue);

    String text = String.valueOf(roundedAmount);
    System.out.println("text + 10: " + (text + 10));
    System.out.println("Integer.parseInt(text) + 10: "
        + (Integer.parseInt(text) + 10));
  }
}
