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
public class ejer55 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // serie de figonachi
        Scanner sc = new Scanner (System.in);
        int a =0, b=1, n;
        System.out.println("n:");
        n = sc.nextInt();
        for (; a <= n;) {
            System.out.println(a+"");
            int t = a+b;
            a=b;
            b=t;
               
        }
        
    }
    
}
