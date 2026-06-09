/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen01;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class examen {
       
   static Scanner sc = new Scanner(System.in);
   static int ventaRegistradas = 0;
   static int cantidadEstudiantes = 0;
   static int productosRegistrados = 0;
   static double saldo = 1000;
   static String producto = "";
   static int cantidad = 0;
   static double precio = 0;
   
   public static boolean login() {
       String usuario;
       String clave;
       System.out.println("Usuario: ");
       usuario = sc.nextLine();
       System.out.println("Clave: ");
       clave = sc.nextLine();
       if(usuario.equals("admin") && clave.equals("123")){
           System.out.println("Bienvenido al sistema");
           return true;
     }else{
           System.out.println("Usuario o clave incorrecta");
       return false;
       }
       }
       public static void menu (){
           System.out.println("== MENU==");
           System.out.println("1. Registro de ventas");
           System.out.println("2. Sistema de estudiantes");
           System.out.println("3. Cajero automatico");
           System.out.println("4. Inventario");
           System.out.println("5. Tabla matematica");
           System.out.println("6. Recursividad mostrar");
           System.out.println("7. Reporte general");
           System.out.println("8.   Salir");
           System.out.println("Opcion:");
           
       }
       public static void ventas(){
           double venta = 1;
           double suma = 0;
           double mayor = 0;
         int cantidadVentas = 0;
         int mayores500 = 0;
         while (venta > 0) {
             System.out.println("Ingrese venta");
             venta = sc.nextDouble();
             if (venta > 0){
                 suma = suma + venta;
             cantidadVentas++;
             if ( venta > mayor){
                 mayor = venta;
             }
             if (venta > 500){
                 mayores500++;
             }
             }
             
         }
        ventaRegistradas = cantidadVentas;
           System.out.println("Cantidad ventas: " + cantidadVentas);
           System.out.println("Monto acumulado:" + suma);
           if (cantidadVentas > 0){
               System.out.println("Promedio :" + suma);
           }
           System.out.println("Venta mayor:" + mayor);
           System.out.println("Mayores a 500:" + mayores500);
       }
       public static void estudiantes(){
          double nota;
          double suma = 0;
          double mayor = 0;
          double menor = 20;
          
          int aprobados = 0;
          int desaprobados = 0;
           System.out.println("Cantidad estudiantes:");
           cantidadEstudiantes = sc.nextInt();
           for (int i = 1; i <= cantidadEstudiantes; i++) {
               System.out.println("Ingrese nota: ");
               nota = sc.nextDouble();
               suma = suma + nota;
               if (nota > mayor){
                   mayor = nota;
               }
               if (nota < menor){
                   menor = nota;
               }
               if (nota >= 11){
                   aprobados++;
               }else{
                   desaprobados++;
               }
           }
           System.out.println("Nota mayor : " + mayor);
           System.out.println("Nota menor : " + menor);
           System.out.println("Promedios : " + (suma / cantidadEstudiantes));
           System.out.println("Desaprobados : " + desaprobados);           
       }
   public static void cajero(){
       int opcion = 0;
       double dinero;
       do {
           System.out.println("1. Consultar saldo");
           System.out.println("2. Depositar");
           System.out.println("3. Retirar");
           System.out.println("Salir");
           opcion = sc.nextInt();
           switch (opcion){
               case 1:
                   System.out.println("Saldo: " + saldo);
                   break;
               case 2:
                   System.out.println("Depositar: ");
                   dinero = sc.nextDouble();
                   saldo = saldo + dinero;
                   break;
               case 3:
                   System.out.println("Retirar:");
                   dinero = sc.nextDouble();
                   if (dinero <= saldo) {
                      saldo = saldo - dinero;
                   } else {
                       System.out.println("Saldo insuficiente");
                   }
                   break;
           }
       } while (opcion !=4);
   }
   public static void inventario(){
       int opcion = 0;
     
  }
  public static void tabla (){
      int numero;
      System.out.println("Ingrese numero:");
      numero = sc.nextInt();
      
      for (int i = 1; i <= 12; i++) {
          System.out.println(numero + "x" + i + "=" + (numero * i));
      }
  }
   
   public static void numeros(){
       int n;
       System.out.println("Ingrese numero: ");
       n = sc.nextInt();
       
       mostrar (n, 1);
   }
   public static void mostrar(int n, int i){
       if (i <= n){
           System.out.println(i);
           mostrar(n, i + 1);
       }
   }
   public void factorialNumero(){
       int n; 
       System.out.println("Ingrese numero");
   }
           
   public static void reporte(){
       System.out.println("Ventas Resgistradas: " + ventaRegistradas);
       System.out.println("Cantidad estudiantes: "+ cantidadEstudiantes);
       System.out.println("Productos registrados: "+ productosRegistrados);
       System.out.println("Saldo actual" + saldo);
   }
   
   
    public static void main(String[] args) {
        int opcion = 0;
        if (login()){
            do {
                menu();
                opcion = sc.nextInt();
                switch (opcion){
                    case 1:
                        ventas();
                        break;
                    case 2:
                        estudiantes();
                        break;
                    case 3:
                      cajero ();
                      break;
                    case 4:
                      inventario();
                      break;
                    case 5:
                        tabla();
                        break;
                    case 6:
                    numeros();
                    break;
                    case 7:
                     reporte();
                     break;
                    case 8:
                        System.out.println("Programa terminado");
                     break;
                }
            }while (opcion !=8    );
        }
    }
    
}
