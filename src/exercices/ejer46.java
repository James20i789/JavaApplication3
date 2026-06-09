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
public class ejer46 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        double total =0;
        double costo;
         while (true){
             System.out.println("Calculo de productos");
        System.out.println("Ingrese productos");
        costo = sc.nextDouble();
        if (costo==0) {
            break;
            
        }
        total+=costo;
             
         }
      
        
      
            
    }
        
    }
    

