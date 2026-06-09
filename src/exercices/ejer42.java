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
public class ejer42 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n, i=2;
        System.out.println("Ingrese un numero");
        n=sc.nextInt();
        sc.close();
        while (i<=n) {
            int j = 1;
            int div=0; //variable para contar 
            while(j<i/2) {
                if (i%j==0) {
                    div++;
                }
                j++;
            }
            if (div==1) {
                System.out.println(i);
            }
            i++;
    }
    
  }
}