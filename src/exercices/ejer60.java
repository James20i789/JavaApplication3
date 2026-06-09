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
public class ejer60 {
   public static void init () {
       Scanner sc = new Scanner (System.in);
       int a;
       a = sc.nextInt();
       factorial (a);
       sc.close();
   }
    
    public static void factorial(int a) {
      int fac=1;
        for (int i = 1; i <=a ; i++) {
          fac*=i;
                
        }System.out.println("factorial de" +a+"="+fac);
    }
    
    public static void main(String[] args) {
        init(); 
    }
}
