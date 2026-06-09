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
public class ejer61 {
  public static void init(){
    Scanner sc = new Scanner (System.in);
    int n;
      System.out.println("Enter n:");
      n = sc.nextInt();
      fibonnaci(0,1,n);
      sc.close();
  }
    public static void fibonnaci(int a, int b,int n) {
        if (a>n) {
            return;
            
        }
        System.out.println(a+"");
        //llamda recursiva
        fibonnaci(b,a+b,n);
    }
    public static void main(String[] args) {
        init(); 
    }
}
