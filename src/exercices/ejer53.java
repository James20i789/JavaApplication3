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
public class ejer53 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //numeros pares
        Scanner sc = new Scanner (System.in);
        int num;
        System.out.println("Ingrese un numero");
        num = sc.nextInt();
        System.out.println("Numeros pares "+ num + ":");
        for (int i = 0; i <= num; i++) {
            if (i % 2 ==0){
                System.out.println(""+i);
            }
        }
    }
    
}
