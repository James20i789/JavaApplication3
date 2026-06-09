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
public class ejer02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int op, movimientos =0;
        double saldo=1000, dinero;
        do {
            System.out.println("Saldo");
            System.out.println("Depositar");
            System.out.println("Retirar");
            System.out.println("Movimientos");
            System.out.println("Salir");
            op=sc.nextInt();
            switch (op){
                case 1:
                    System.out.println("Saldo: "+saldo);
                    break;
                case 2:
                    System.out.println("Dinero: ");
                    dinero = sc.nextDouble();
                    saldo +=dinero;
                    movimientos++;
                    break;
                case 3:
                    System.out.println("Retirar:");
                    dinero = sc.nextDouble();
                    if (dinero <=saldo){
                        saldo -= dinero;
                       movimientos++;
                    }
                    break;
                case 4:
                    System.out.println("Movimientos: "+ movimientos);
                    break;
            } 
        } while (op !=5);
    }
    
}
