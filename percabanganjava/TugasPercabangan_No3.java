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

public class TugasPercabangan_No3 {
      public static void main(String[] args) {
      Scanner parkir = new Scanner(System.in);   
      
      System.out.print("Masukkan jam masuk parkir: ");
      int masukParkir = parkir.nextInt();
      System.out.print("Masukkan jam keluar parkir: ");
      int keluarParkir = parkir.nextInt();
      
      int biayaParkir = 0;
      if(keluarParkir > masukParkir){
         if(keluarParkir - masukParkir <= 2){
            biayaParkir = 1500;
            } else {
              biayaParkir = ((keluarParkir - masukParkir - 2) * 1000) + 1500;
            }
          } else {
              biayaParkir = (((keluarParkir + 12) - masukParkir - 2) * 1000) + 1500;
          }
      
          System.out.println("Total biaya parkir : " + biayaParkir);
      }    
}
