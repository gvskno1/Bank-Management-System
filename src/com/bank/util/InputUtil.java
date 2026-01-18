package com.bank.util;

import java.util.Scanner;

public class InputUtil {

    private static final Scanner scanner = new Scanner(System.in);

    public static int readInt(String msg) {
        System.out.print(msg);
        while (!scanner.hasNextInt()) {
            System.out.print("Enter valid number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static double readDouble(String msg) {
        System.out.print(msg);
        while (!scanner.hasNextDouble()) {
            System.out.print("Enter valid amount: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    public static String readString(String msg) {
        System.out.print(msg);
        return scanner.next();
    }
}
