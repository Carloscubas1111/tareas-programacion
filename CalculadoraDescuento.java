import java.util.Scanner;

public class CalculadoraDescuento {

    public static void main(String[] args) {
      
        Scanner entrada = new Scanner(System.in);

        double montoCompra;
        double descuento;
        int porcentajeDescuento;
        double totalAPagar;
        
        
        System.out.println("========================================");
        System.out.println("  SISTEMA DE CÁLCULO DE DESCUNTOS      ");
        System.out.println("========================================");
        System.out.println();
        
        
        System.out.print("Ingrese el monto de la compra: L. ");
        montoCompra = entrada.nextDouble();
        
        
        if (montoCompra < 0) {
            System.out.println("Error: El monto no puede ser negativo.");
        } else {
           
            if (montoCompra > 1000) {
                
                porcentajeDescuento = 10;
                descuento = montoCompra * 0.10;
            } else {
               
                porcentajeDescuento = 5;
                descuento = montoCompra * 0.05;
            }
            
            
            totalAPagar = montoCompra - descuento;
            System.out.println();
            System.out.println("========================================");
            System.out.println("         RESULTADO DEL CÁLCULO            ");
            System.out.println("========================================");
            System.out.printf("Monto original:        L. %.2f%n", montoCompra);
            System.out.println("Porcentaje de descuento: " + porcentajeDescuento + "%");
            System.out.printf("Monto de descuento:    L. %.2f%n", descuento);
            System.out.printf("Total a pagar:          L. %.2f%n", totalAPagar);
        }
        
       
        entrada.close();
    }


}
    
