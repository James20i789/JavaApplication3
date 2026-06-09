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
public class ejer43 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0, b=1, i = 1, n;
        System.out.println("Ingrese ºN:");
        n= sc.nextInt();
        sc.close();
        while (a<=n) {
            System.out.println(a+"");
            int t = a+b;
            a = b;
            b=t;
            i++;
        }
    }
    
}
