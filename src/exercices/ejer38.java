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
public class ejer38 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int i=2, n;
        System.out.println("ingrese numero");
        n = leer.nextInt();
        leer.close();
        while (i<=n) {
        System.out.println(""+i);
        i+=2;
    }
        
    }
    
}
