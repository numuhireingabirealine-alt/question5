/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.questio5;

/**
 *
 * @author PC
 */
import java.util.Scanner;

public class Questio5 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double price;
        double total = 0;

        do {
            System.out.print("Enter item price (-1 to stop): ");
            price = input.nextDouble();

            if (price != -1) {
                total = total + price;
            }

        } while (price != -1);

        System.out.println("Total price = " + total);
    }
}
