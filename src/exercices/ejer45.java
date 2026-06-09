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
public class ejer45 {

    /**
     * @param args the command line arguments
     */
    //bloqueo de contraseña
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String password="1234";
        int intentos = 0;
        while (intentos <=3) {
            System.out.println("ingrese clave:");
            String ingresoClave = sc.nextLine();
           if (ingresoClave.equals(password)) {
               System.out.println("acceso correcto");
               return;
           }
           intentos++;
        }
        System.out.println("Acceso bloqueado");
    }
    
}
