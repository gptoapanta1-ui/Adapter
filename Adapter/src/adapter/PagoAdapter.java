/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

/**
 *
 * @author labesp
 */
public class PagoAdapter implements Pago{
    private  Pagoeuro pagoeuro;
    private  PesoColombiano pagocolombiano;
    private  PagarReal pagoreal;

    public PagoAdapter(Pagoeuro pagoeuro, PesoColombiano pagocolombiano, PagarReal pagoreal) {
        this.pagoeuro = pagoeuro;
        this.pagocolombiano = pagocolombiano;
        this.pagoreal = pagoreal;
    }

    @Override
    public void pagar(double monto, int opcion) {
      switch (opcion){
            case 1:
                System.out.println("Pago Euro");
            double euro= monto*0.84;
            pagoeuro.PagarEuros(euro);
            break;
            case 2:
                System.out.println("Pago Reales Brasilenios");
              double reales = monto * 5.19;
              pagoreal.PagarReal(reales);
            break;
            case 3 :
                System.out.println("Pago Pesos Colombiano");
                double pesos= monto *3651.77;
                pagocolombiano.PagarColombiano(pesos);
            break;
            case 4: 
                System.out.println("Muchas Gracias Por su compra");
            break;
            default :
                System.out.println("No se seleccion una opcion correcta");
            break; }

   

    
}
 }
   