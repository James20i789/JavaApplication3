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
public class ejer39 {

    /**
     * @param args the command line arguments
     */
    //sumatoria de un numero limite ingresado por teclado
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int i = 1, total=0, n;
        System.out.println("Ingrese un numero:");
        n = leer.nextInt();
        leer.close();
        while (i<=n){
            total +=i;
        i++;
        }
            System.out.println("Resultado:"+total);
        
           
        
                
    }
    
}
