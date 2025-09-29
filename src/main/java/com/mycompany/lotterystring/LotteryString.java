/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lotterystring;

import java.util.Scanner;

public class LotteryString {
    public static void main(String[] args) {
        
        int lotteryNumber = (int)(Math.random() * 90 + 10); // ensures 2-digit (10–99)
        String lottery = String.valueOf(lotteryNumber);

        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your lottery pick (two digits): ");
        String guess = input.next();

        // Display lottery number
        System.out.println("The lottery number is " + lottery);

        if (guess.equals(lottery)) {
            System.out.println("Exact match: you win $10,000");
        } 
        else if (guess.charAt(0) == lottery.charAt(1) && guess.charAt(1) == lottery.charAt(0)) {
            System.out.println("Match all digits: you win $3,000");
        } 
        else if (lottery.contains(String.valueOf(guess.charAt(1))) ||
                lottery.contains(String.valueOf(guess.charAt(0)))) {
            System.out.println("Match one digit: you win $1,000");
        } 
        else {
            System.out.println("Sorry, no match");
        }
    }
}


