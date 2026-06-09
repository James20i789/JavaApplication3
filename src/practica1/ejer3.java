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
public class ejer3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int i=1;
        System.out.println("Ingrese los numeros del 1 al 5");
        i= sc.nextInt();
        while (i<=50){
            System.out.println((i*i)+ " ");
         i++;   
        }
    }
    
}
