/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

/**
 *
 * @author 24075770
 */
public class Percentages {

    public static void main(String[] args) 
    {
       double numb1 = 1;
       double numb2 = 2;
       computePercentage(numb1, numb2);
       computePercentage(numb2, numb1);
    }
    public static void computePercentage(double numb1, double numb2){
        double percentage = (numb1/numb2) * 100;
        System.out.println(numb1 +" is " + percentage + " percent of " + numb2);
        
    }
}

