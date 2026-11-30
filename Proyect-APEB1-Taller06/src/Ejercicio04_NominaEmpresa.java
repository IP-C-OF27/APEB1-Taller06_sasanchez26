import java.util.Scanner;
/**
 * Ejercicio 04: Nómina empresa: Realizar un programa Java que permita pedir 
 * por teclado el nombre de 5 empleados. Por cada empleado se debe solicitar el 
 * nombre, numero de días trabajados y costo del día trabajo. Calcular el valor 
 * a cancelar por la empresa para cada empleado. Presentar un reporte como el 
 * siguiente:
NOMBRE      NUMERO DE DÍAS TRABAJADOS	COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1              10                  $2.5              $25
Nombre 2              11                  $2                $22
Nombre 3              9                   $3                $27
Nombre 4              5                   $4                $20
Nombre 5              12                  $2                $24
 * @author Santiago Sánchez
 * @version 1.0
 */
public class Ejercicio04_NominaEmpresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre; 
        String result = "NOMBRE\t\tNUMERO DE DIAS TRABAJADOS\tCOSTO DEL DIA\t"
                + "CANTIDAD A CANCELAR\n";
        int dias;
        double costoDia, cantCancelar;
        for (int cont = 1; cont <= 5; cont++) {
            System.out.println("Empleado: " + cont);
            System.out.print("Nombre: ");
            nombre = tcl.nextLine();
            System.out.print("Nro de dias trabajados: ");
            dias = tcl.nextInt();
            System.out.print("Costo del dia: ");
            costoDia = tcl.nextDouble();
            tcl.nextLine();
            cantCancelar = dias * costoDia;
            result += nombre + "\t\t" + dias + "\t\t\t" + costoDia + "\t" + 
                    cantCancelar + "\n";
        }
        System.out.println("\n" + result);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Empleado: 1
Nombre: Santiago
Nro de dias trabajados: 10
Costo del dia: 2,5
Empleado: 2
Nombre: Alejandro
Nro de dias trabajados: 11
Costo del dia: 2
Empleado: 3
Nombre: Miguel
Nro de dias trabajados: 9
Costo del dia: 3
Empleado: 4
Nombre: Andres
Nro de dias trabajados: 5
Costo del dia: 4
Empleado: 5
Nombre: Angel
Nro de dias trabajados: 12
Costo del dia: 2

NOMBRE		NUMERO DE DIAS TRABAJADOS	COSTO DEL DIA	CANTIDAD A CANCELAR
Santiago		10			2.5                 25.0
Alejandro		11			2.0                 22.0
Miguel                  9			3.0                 27.0
Andres                  5			4.0                 20.0
Angel                   12			2.0                 24.0

BUILD SUCCESSFUL (total time: 1 minute 0 seconds)
 */