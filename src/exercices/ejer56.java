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
public class ejer56 {

   public static void saludar (String nombre){
       System.out.println("Hola:" + nombre);
   }
     
           
           
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String name;
        System.out.println("ingrese nombre");
        name = sc.nextLine();
        saludar (name);
        
        
    }
    
}
