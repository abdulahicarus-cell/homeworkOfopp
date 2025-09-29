/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lotterystring;

import java.util.Scanner;

/**
 *
 * @author hp
 */
public class hextoDecimal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask user for a single hex digit
        System.out.print("Enter a hexadecimal digit (0-9, A-F): ");
        String hex = input.next().toUpperCase();  // Convert input to uppercase

        // Validate input length
        if (hex.length() != 1) {
            System.out.println("Error: Please enter exactly one character.");
            return;
        }

        char ch = hex.charAt(0);
        int decimalValue;

        if (ch >= '0' && ch <= '9') {
            decimalValue = ch - '0';  // Convert char '0'-'9' to int 0-9
            System.out.println("Decimal value: " + decimalValue);
        } else if (ch >= 'A' && ch <= 'F') {
            decimalValue = 10 + (ch - 'A');  // Convert 'A'-'F' to 10-15
            System.out.println("Decimal value: " + decimalValue);
        } else {
            System.out.println("Error: Invalid hexadecimal digit.");
        }
    }
}
    

