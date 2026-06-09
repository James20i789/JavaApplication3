/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica03;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class ejer03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, aprobados = 0,desaprobados = 0;
        double nota, suma =0, mayor =0, menor = 20;
        System.out.println("Cantidad: ");
        n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println("Nota: ");
            nota = sc.nextDouble();
          suma += nota;
          if (nota > mayor){
              mayor = nota;
          }
          if (nota < menor){
              menor = nota;
          }
          if (nota >=11){
              aprobados++;
          } else{
              desaprobados++;
          }
            
        }
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor:" + menor);
        System.out.println("Promedio:" + (suma/n));
        System.out.println("Aprobados:" + aprobados);
        System.out.println("Desaprobados"+ desaprobados);
              
    }
    
}
