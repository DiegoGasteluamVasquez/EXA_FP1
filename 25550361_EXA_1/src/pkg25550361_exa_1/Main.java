/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pkg25550361_exa_1;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        // TODO code application logic 
       int nata, C,CA;
       System.out.println("CAPTURA LOS TIEMPOS:");
       System.out.println("escribe el tiempo de natacion");
       nata = captu.nextInt();
       System.out.println("ESCRIBE EL TIEMPO DE CICLISMO:");
       C = captu.nextInt();
       System.out.println("CAPTURA EL TIEMPO CARRERA");
       CA = captu.nextInt();
       if(nata <=120 && nata >=60){
           System.out.println("CLASIFICACION exelente");
       }else if(C <=120 && C >=60){
            System.out.println("CLASIFICACION exelente");
       }else if (CA <=120 && CA >60){
            System.out.println("CLASIFICACION exelente");
       }else{
           System.out.println("CLASIFICACION REGULAR");
       }
    
    
       
       
    }
    
}
