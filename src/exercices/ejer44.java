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
public class ejer44 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int i=1, n;
        long fac=1;
        
        System.out.println("ingrese n:");
        n = sc.nextInt();
        sc.close();
        while (i<=n) {
            fac*=i ;
            i++;
                    
        }
                System.out.println("resultado:"+fac);
                
    }
    
}
