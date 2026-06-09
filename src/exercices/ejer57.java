/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercices;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class ejer57 {

   public static void init (){
       Scanner sc = new Scanner (System.in);
       int n;
       System.out.println("enter number:");
       n = sc.nextInt();
       //llamar al metodo de proceso
       sc .close();
   }
    public static void sumNumbers(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println("" + i);
        }
    }
    public static void main(String[] args) {
        init();
    }
}
