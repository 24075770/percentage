/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2;

/**
 *
 * @author 24075770
 */
import java.util.Scanner;
public class Percentages2 
{    
public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
    System.out.print("Enter number 1: ");
    double numb1 = input.nextDouble();
    System.out.print("Enter number 2: ");
    Double numb2 = input.nextDouble();
            
    computePercent(numb1, numb2);
    computePercent(numb2, numb1);
            
}
public static void computePercent(double numb1, double numb2)  {
double percent = (numb1/numb2) * 100;
System.out.println(numb1 + " is " + percent + "percent of " + numb2);
}

}   
