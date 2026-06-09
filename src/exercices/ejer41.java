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
public class ejer41 {

    /**
     * @param args the command line arguments
     */
    //tabla de multiplicar completa
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i=1,n;
        System.out.println("ingrese un numero");
        n = sc.nextInt();
        sc.close();
        while (i<=n) {
            int j=1;
            while (j<=12){
                System.out.println(i + "x" + j+"="+i*j+"\t");
                
             j++;
            }
            System.out.println();
            i++;
        }
        
        
    }
    
}
