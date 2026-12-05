/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.question5;

/**
 *
 * @author PC
 */
import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        int count = 0;

        while (number > 0) {
            number = number / 10;
            count++;
        }

        System.out.println("Number of digits = " + count);
    }
}
