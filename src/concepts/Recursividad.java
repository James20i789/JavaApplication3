/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package concepts;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class Recursividad {
    static int globaln;
public static void init () {
    Scanner sc = new Scanner (System.in);
    int n;
    System.out.println("Enter n:");
    globaln = sc.nextInt();
     SumNumber(globaln);
    sc.close();
    
} 
    public static int SumNumber(int n) {
        if (n==1) {
            return 1;
        }
        //llamada recursividad
        int result = n + SumNumber ( n-1);
        if (globaln ==n) {
            System.out.println("resultado"+result);
        }
           return result;
    }
    public static void main(String[] args) {
        init(); 
    }
}

