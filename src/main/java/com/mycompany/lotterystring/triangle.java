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
public class triangle {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input coordinates of the three points
        System.out.println("Enter x1: ");
        double x1 = input.nextDouble();
        System.out.println("Enter y1: ");
        double y1 = input.nextDouble();

        System.out.println("Enter x2: ");
        double x2 = input.nextDouble();
        System.out.println("Enter y2: ");
        double y2 = input.nextDouble();

        System.out.println("Enter x3: ");
        double x3 = input.nextDouble();
        System.out.println("Enter y3: ");
        double y3 = input.nextDouble();

        // Calculate lengths of sides
        double a = distance(x2, y2, x3, y3); // side opposite angle A
        double b = distance(x1, y1, x3, y3); // side opposite angle B
        double c = distance(x1, y1, x2, y2); // side opposite angle C

        // Use Law of Cosines to find angles
        double angleA = Math.toDegrees(Math.acos((b*b + c*c - a*a) / (2*b*c)));
        double angleB = Math.toDegrees(Math.acos((a*a + c*c - b*b) / (2*a*c)));
        double angleC = Math.toDegrees(Math.acos((a*a + b*b - c*c) / (2*a*b)));

        // Display the results
        System.out.println("A: " + String.format("%.2f", angleA));
        System.out.println("B: " + String.format("%.2f", angleB));
        System.out.println("C: " + String.format("%.2f", angleC));

        input.close();
    }

    // Method to calculate distance between two points
    public static double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }
}
    

