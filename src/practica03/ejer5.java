/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica03;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class ejer5 {  
public static int factorial (int n){
    if (n==1){
        return 1;
        
    }
    return n * factorial (n-1);
}
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n;
        System.out.println("Numero");
        n = sc.nextInt();
        System.out.println(factorial(n));
    }
    
}
