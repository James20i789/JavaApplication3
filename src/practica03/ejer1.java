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
public class ejer1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad, cantidad = 0, mayores = 0, mayor = 0;
        double suma = 0, promedio;
        System.out.println("Ingrese edad(0 a terminar");
        edad = sc.nextInt();
        while (edad > 0) { 
            suma += edad;
            cantidad++;
            if (edad >= 18) {
                mayores++;

            }
            if (edad > mayor) {
                mayor = edad;
            }
            System.out.println("Ingrese edad 0 para terminar");
            edad = sc.nextInt();
        }
        if (cantidad > 0) {
            promedio = suma / cantidad;
        } else {
            promedio = 0;

        }
        System.out.println("Datos");
        System.out.println("Cantidad total de traabajadores" + cantidad);
        System.out.println("promedio de edades:" + promedio);
        System.out.println("mayores o iguales a 18" + mayores);
        System.out.println("edad mayor ingresada" + mayor);
        sc.close();

    }

}
