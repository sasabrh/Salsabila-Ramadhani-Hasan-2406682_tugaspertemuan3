/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.percabanganjava;

/**
 *
 * @author sasa
 */

import java.util.Scanner;

public class TugasPercabangan_No1 {
      public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      
      System.out.print("Masukkan 3 buah bilangan (integer): ");
      int input1 = input.nextInt();
      int input2 = input.nextInt();
      int input3 = input.nextInt();
      System.out.println("");
      
      if(input1 > 999 && input1 < 10000){
          System.out.println("Masukan ke-1 (" + input1 + ") berupa ribuan.");
      } if(input2 > 999 && input2 < 10000){
          System.out.println("Masukan ke-2 (" + input2 + ") berupa ribuan.");
      } if(input3 > 999 && input3 < 10000){
          System.out.println("Masukan ke-3 (" + input3 + ") berupa ribuan.");
      } else {
          System.out.println("Tidak ada masukan yang berupa ribuan.");
      }     
}
    
}
