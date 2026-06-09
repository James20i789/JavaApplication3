/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practice02;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class ejer04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int i;
        System.out.println("Ingrese numero");
        i = sc.nextInt();
        while (i>=0){
            System.out.println(i);
            i--;
        }
            
        }
}