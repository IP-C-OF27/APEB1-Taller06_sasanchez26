import java.util.Scanner;
/**
 * Ejercicio 08: Serie numérica 3: Generar e imprimir la siguiente serie y su 
 * sumatoria: 
 * sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
 * @author Santiago Sánchez
 * @version 1.0
 */
public class Ejercicio08_SerieNumerica3
{
    public static void main(String[] args) 
    {
        Scanner tcl = new Scanner(System.in);
        int numerador = 1;
        double sumatoria = 0;
        String serie = "sumatoria = ";
        for (int cont = 1; cont <= 10; cont++) 
        {
            double num = (double)numerador /cont;
            if (cont % 2 != 0)
            {
                sumatoria -= num;
                serie += "-(" + numerador + "/" + cont + ")";
            } else 
            {
                sumatoria += num;
                serie += "+(" + numerador + "/" + cont + ")";
            }
        }
            System.out.println(serie + "=" + sumatoria);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)=
-0.6456349206349207
BUILD SUCCESSFUL (total time: 0 seconds)
 */