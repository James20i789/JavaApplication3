/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package concepts;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class Unit2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        String cad1, cad2;
        System.out.println("cadena1:");
        cad1 = sc.nextLine();
        System.out.println("cadena2:");
        cad2 = sc.nextLine();
        sc.close();
        System.out.println("compareTo ==>"+ cad1.compareTo(cad2));
        if (cad1.compareTo(cad2)<0) {
            System.out.println(cad1+"Antes que"+ cad2);
        } else if (cad1.compareTo(cad2)>0){
            System.out.println(cad1+"Despues de "+cad2);
        } else if (cad1.compareTo(cad2)==0){
            System.out.println("son iguales");
        }
         
        
        
        
    }
    
}
