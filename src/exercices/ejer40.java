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
public class ejer40 {

    /**
     * @param args the command line arguments
     */
    //tabla de multiplicar de un solo digito
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i=1, n;
        System.out.println("ingrese un numero");
        n=sc.nextInt();
        sc.close();
        while (i<=12){
            System.out.println(n+"X"+i+"="+n*i);
            i++;
        }
    }
    
}
