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
public class ejer51 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n;
        System.out.println("Ingrese el numero");
        n = sc.nextInt();
        sc.close();
        int suma = 0;
        for (int i = 1; i <= n; i++) {
            int fac = 1;
            for (int j = 1; j<= 1; j++) {

            fac*=j;
            }
            System.out.println("fac:"+fac);
            suma+=fac;
        }
        System.out.println("sumatoria"+suma);
            }
            
        }
    
    

