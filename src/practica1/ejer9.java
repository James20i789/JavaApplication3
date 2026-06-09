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
public class ejer9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String adivina="15";
        int intentos = 1;
        while (intentos <=5) {
            System.out.println("ingrese numero:");
            String ingresoClave = sc.nextLine();
           if (ingresoClave.equals(adivina)) {
               System.out.println("lo lograste");
               return;
           }
           intentos++;
        }
        System.out.println("Fallaste");
    }
    
}
    
    

