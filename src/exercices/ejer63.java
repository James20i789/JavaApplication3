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
public class ejer63 {
    public static void init () {
    Scanner sc = new Scanner(System.in);
        System.out.println("enter n:");
        int n= sc.nextInt();
        convertir (n);
        sc.close();
            }
                                             
    public static void convertir (int n) {
        if (n==0){
            return;
        }
          convertir (n/2);
          System.out.println(n%2);
    }
   public static void main(String[] args) {
        init(); 
    }  
      
}


