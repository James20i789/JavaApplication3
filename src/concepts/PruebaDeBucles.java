/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package concepts;

/**
 *
 * @author REDES-PC3
 */
public class PruebaDeBucles {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      int n=10000000;
      long inicioFor = System.nanoTime();
        for (int i = 1; i <= n; i++) {
            int x=i;
        }
        long finFor = System.nanoTime();
        //while
        
        
        long iniciowhile =System.nanoTime();
        int i=1;
        while (i<=n){
            int x=i;
            i++;
        }
        long finwhile = System.nanoTime();
        
        long inicioDwhile = System.nanoTime();
        int j=0;
        do {
            int x=j;
            j++;
        } while (j<n);
        long finDowhile = System.nanoTime();
        
        System.out.println("For"+(finFor-inicioFor)+ "ns");
        System.out.println("While"+(finwhile-iniciowhile)+"ns");
    }
}



        
               
        



                
    
    



