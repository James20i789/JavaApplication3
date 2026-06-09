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
public class ejer59 {

  public static void init() {
            Scanner sc = new Scanner (System.in);
            int num =1;
            System.out.println("Ingrese numero: ");
            num = sc.nextInt();
            prim (num);
            sc.close();
  }
    public static void prim (int num) {
        System.out.println("Los numeros impares hasta"+num+"son:");
        for (int i = 1; i <= num; i+=2) {
            System.out.println(""+i);
        }
    }
    public static void main(String[] args) {
        init();
    }
}

