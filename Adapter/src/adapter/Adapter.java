/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package adapter;

import java.util.Scanner;

/**
 *
 * @author labesp
 */
public class Adapter {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc= new Scanner(System.in);
        
        Pago pago = new PagoAdapter ( new Pagoeuro(), new PesoColombiano(),new PagarReal());
        System.out.println("Ingrese el motnto a cobrar en dolares");
        double dinero= sc.nextDouble();
        int opcion = 0;
        do {
            
            System.out.println("Sistema de precios");
            System.out.println("1. Euros");
            System.out.println("2. Reales Brasilenios");
            System.out.println("3. Pesos Colombianos");
            System.out.println("4. Salir");
            opcion=sc.nextInt();
            pago.pagar(dinero, opcion);
            
        }while(opcion != 4);
        
        
    }
    
}
