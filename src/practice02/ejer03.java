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
public class ejer03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int numero, contador=0;
        System.out.println("Ingrese numeros");
        numero = sc.nextInt();   
        while (numero!=0){
            if(numero% 2!=0){
                contador++; 
            }
            numero= sc.nextInt();
        }
        System.out.println("Cantidad de numero impares:"+ contador);
        
    }
    
}
