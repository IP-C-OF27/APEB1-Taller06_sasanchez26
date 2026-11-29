import java.util.Scanner;
/**
 * Ejercicio 06: Reporte de notas: Generar un programa Java que permita ingresar 
 * 4 estudiantes; por cada uno de ellos ingresar el nombre del estudiante, el 
 * promedio de ciclo. Presentar el siguiente reporte
NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1               10           Aprobado
Estudiante 2               6.9          Reprobado
Estudiante 3               7            Aprobado
Estudiante 4               5            Reprobado
Atención: con base al valor del promedio, usted debe asignar en cada registro 
* el ESTADO de: Aprobado o Reprobado. (Nota: se reprueba cuando la nota es menor 
* a 7 pts.)
 * @author Santiago Sánchez
 * @version 1.0
 */
public class Ejercicio06_ReporteNotas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, estado;
        double promedioCiclo;
        String reporte = "NOMBRE DEL ESTUDIANTE\tPROMEDIO\tESTADO\n";
        for (int cont = 1; cont <= 4; cont++) 
        {
            System.out.print("Ingrese el nombre del estudiante " + cont + ": ");
            nombre = tcl.nextLine();
            System.out.print("Ingrese el promedio de ciclo del estudiante: ");
            promedioCiclo = tcl.nextDouble();
            tcl.nextLine();
            if (promedioCiclo >= 7)
                estado = "Aprobado";
            else
                estado = "Reprobado";
            reporte += nombre + "\t\t" + promedioCiclo + "\t\t" + estado + "\n"; 
        }
        System.out.println("\n" + reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese el nombre del estudiante 1: Estudiante 1
Ingrese el promedio de ciclo del estudiante: 10
Ingrese el nombre del estudiante 2: Estudiante 2
Ingrese el promedio de ciclo del estudiante: 6,9
Ingrese el nombre del estudiante 3: Estudiante 3
Ingrese el promedio de ciclo del estudiante: 7
Ingrese el nombre del estudiante 4: Estudiante 4
Ingrese el promedio de ciclo del estudiante: 5

NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1		10.0		Aprobado
Estudiante 2		6.9		Reprobado
Estudiante 3		7.0		Aprobado
Estudiante 4		5.0		Reprobado
BUILD SUCCESSFUL (total time: 39 seconds)
 */