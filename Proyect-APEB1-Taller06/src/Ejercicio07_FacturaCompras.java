import java.util.Scanner;
/**
 * Ejercicio 07: Factura de compras: Una empresa de comercialización de 
 * computadoras realiza el proceso de venta haciendo un descuento por tipo de 
 * cliente:
Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los 
* siguiente datos:
Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente reporte:

Cliente tipo 1, compra computadora con precio $100 
 * @author Santiago Sánchez
 * @version 1.0
 */
public class Ejercicio07_FacturaCompras 
{
    public static void main(String[] args) 
    {
        Scanner tcl = new Scanner(System.in);
        String nombre;
        String reporte = "";
        double costoCompu, descuento, totalPago;
        int tipocliente;
        for (int cont = 1; cont <= 7; cont++) 
        {
            System.out.print("Ingrese el nombre del cliente " + cont + ": ");
            nombre = tcl.nextLine();
            System.out.print("Ingrese el costo de la computadora: ");
            costoCompu = tcl.nextDouble();
            System.out.print("Ingrese el tipo de cliente: ");
            tipocliente = tcl.nextInt();
            tcl.nextLine();
            switch (tipocliente) 
            {
                case 1:
                    descuento = costoCompu * 0.10;
                    break;
                case 2:
                    descuento = costoCompu * 0.20;
                    break;
                default:
                    descuento = 0;
                    break;
            }
            totalPago = costoCompu - descuento;
            reporte += nombre + " Cliente tipo " + tipocliente + ", compra "
                    + "computadora con precio " + costoCompu + ", su total a "
                    + "pagar es: " + totalPago + "\n";
        }
        System.out.println("\n" + reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese el nombre del cliente 1: Santiago
Ingrese el costo de la computadora: 100
Ingrese el tipo de cliente: 1
Ingrese el nombre del cliente 2: Miguel
Ingrese el costo de la computadora: 350
Ingrese el tipo de cliente: 2
Ingrese el nombre del cliente 3: Alejandro
Ingrese el costo de la computadora: 1000
Ingrese el tipo de cliente: 2
Ingrese el nombre del cliente 4: Andres
Ingrese el costo de la computadora: 585
Ingrese el tipo de cliente: 1
Ingrese el nombre del cliente 5: Angel
Ingrese el costo de la computadora: 325
Ingrese el tipo de cliente: 3
Ingrese el nombre del cliente 6: Yohana
Ingrese el costo de la computadora: 775
Ingrese el tipo de cliente: 1
Ingrese el nombre del cliente 7: Sofia
Ingrese el costo de la computadora: 650
Ingrese el tipo de cliente: 3

Santiago Cliente tipo 1, compra computadora con precio 100.0, su total a pagar es: 90.0
Miguel Cliente tipo 2, compra computadora con precio 350.0, su total a pagar es: 280.0
Alejandro Cliente tipo 2, compra computadora con precio 1000.0, su total a pagar es: 800.0
Andres Cliente tipo 1, compra computadora con precio 585.0, su total a pagar es: 526.5
Angel Cliente tipo 3, compra computadora con precio 325.0, su total a pagar es: 325.0
Yohana Cliente tipo 1, compra computadora con precio 775.0, su total a pagar es: 697.5
Sofia Cliente tipo 3, compra computadora con precio 650.0, su total a pagar es: 650.0

BUILD SUCCESSFUL (total time: 1 minute 33 seconds)
 */