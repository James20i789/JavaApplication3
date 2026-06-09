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
public class ejer4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int num,contador = 0;
        System.out.println("Ingrese numeros(0para terminar):");
        num = sc.nextInt();
        while (num!= 0) {
            if (num >0){
                contador++;
            }
            System.out.println("Ingrese otro numero");
            num = sc.nextInt();
        }
        System.out.println("Cantidad de positivos:"+ contador);
    }
    
}
