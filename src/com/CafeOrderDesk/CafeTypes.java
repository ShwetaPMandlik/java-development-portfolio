package com.CafeOrderDesk;

public class CafeTypes {
  public static void main(String[] args) {
    char cafeGrade = 'M';
    int baristasOnShift = 3;
    long cupsSinceOpening = 3_450_000_000L;
    boolean isOpen = true;

    System.out.println("Cafe grade: " + cafeGrade);
    System.out.println("Baristas on shift: " + baristasOnShift);
    System.out.println("Cups since opening: " + cupsSinceOpening);
    System.out.println("Is open: " + isOpen);

    int maxInt = Integer.MAX_VALUE;
    System.out.println("Integer.MAX_VALUE: " + maxInt);
    System.out.println("Integer.MAX_VALUE + 1: " + (maxInt + 1));
  }
}
