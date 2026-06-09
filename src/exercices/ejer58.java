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
public class ejer58 {

    public static void init() {
        Scanner sc = new Scanner (System.in);
        String user, password;
        System.out.println("enter the user:");
        user = sc.nextLine();
        System.out.println("enter the password:");
        password = sc.nextLine();
        valid (user,password);
        sc.close();
    }
    public static void valid(String user, String passw) {
        if (user.equals("admin") && passw.equals("admin123")) {
            System.out.println("Success");
        } else {
            System.out.println("error");
        }
        }
    public static void main(String[] args) {
      init();
        }
    }



  
    
    


