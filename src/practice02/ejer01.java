/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practice02;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class ejer01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int numero,    i=2, suma=0;
        System.out.println("Ingrese un numero");
        numero = sc.nextInt();
        while (i<=numero){
            System.out.println(" "+i);
            suma +=i;
            i+=2;
                    
        }
        System.out.println(" "+suma);
    }
    
}
