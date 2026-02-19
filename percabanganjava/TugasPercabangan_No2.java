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

public class TugasPercabangan_No2 {
      public static void main(String[] args) {
      Scanner angka = new Scanner(System.in);
      
      System.out.print("Masukkan 3 buah angka: ");
      int angka1 = angka.nextInt();
      int angka2 = angka.nextInt();
      int angka3 = angka.nextInt();
      System.out.println("");
      
      int nilaiTerbesar = 0;
      if(angka1 > angka2 && angka1 > angka3){
          nilaiTerbesar = angka1;
      } else if(angka2 > angka1 && angka2 > angka3){
          nilaiTerbesar = angka2;
      } else if(angka3 > angka1 && angka3 > angka2){
          nilaiTerbesar = angka3;
      }
      
      System.out.println("Nilai terbesar dari ketiga masukan adalah: " + nilaiTerbesar);
}
}