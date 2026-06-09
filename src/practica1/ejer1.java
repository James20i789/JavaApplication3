/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class ejer1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int i=1 , n;
        System.out.println("Ingrese un numero del 1 al 30");
        n = sc.nextInt();
        while (i<=n) {
        if (i% 3 ==0) {
            System.out.println(i+"");
    }
        i++;
        }
    }
    
}
