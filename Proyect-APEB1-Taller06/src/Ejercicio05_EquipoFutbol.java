import java.util.Scanner;
/**
 * Ejercicio 05: Equipo de futbol: Generar una solución que permita ingresar 
 * jugadores de fútbol; por cada jugador se debe solicitar: Nombre el jugador
 * Posición en el campo de juego, Edad, Estatura. El ciclo de ingreso de 
 * información deberá terminar cuando el usuario lo decida. Se debe imprimir el 
 * siguiente reporte (usar una cadena de acumulación): 
 * Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87
 * @author Santiago Sánchez
 * @version 1.0
 */
public class Ejercicio05_EquipoFutbol 
{
    public static void main(String[] args) 
    {
        Scanner tcl = new Scanner(System.in);
        String nombre, posicion;
        int edad;
        double estatura;
        char respuesta;
        String cadena = "Lista de jugadores:\n";
        int cont = 0;
        double promEdad = 0;
        double promEstatura = 0;
        boolean continuar = true;
        while (continuar)
        {
            cont++;
            System.out.print("Ingrese el nombre del jugador: ");
            nombre = tcl.nextLine();
            System.out.print("Ingrese la posicion de campo del jugador: ");
            posicion = tcl.nextLine();
            System.out.print("Ingrese la edad del jugador: ");
            edad = tcl.nextInt();
            System.out.print("Ingrese la estatura del jugador: ");
            estatura = tcl.nextDouble();
            promEdad += edad;
            promEstatura += estatura;
            cadena += cont + ". " + nombre + " -" + posicion
                    + "-, edad " + edad + ", estatura " + estatura + "\n";
            System.out.println("Desea ingresar otro jugador (S/N)");
            tcl.nextLine();
            respuesta = tcl.nextLine().charAt(0);
            if (respuesta == 'N' || respuesta == 'n')
            {
                continuar = false;
            }   
        }
        if (cont > 0) 
        {
            promEdad = promEdad / cont;
            promEstatura = promEstatura / cont;
        }
        System.out.println("\n" + cadena);
        System.out.println("Promedio de edades: " + promEdad);
        System.out.println("Promedio de estaturas: " + promEstatura);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese el nombre del jugador: Alexander Dominguez
Ingrese la posicion de campo del jugador: Arquero
Ingrese la edad del jugador: 32
Ingrese la estatura del jugador: 1,95
Desea ingresar otro jugador (S/N)
s
Ingrese el nombre del jugador: Xavier Arreaga}
Ingrese la posicion de campo del jugador: Defensa
Ingrese la edad del jugador: 24
Ingrese la estatura del jugador: 1,85
Desea ingresar otro jugador (S/N)
S
Ingrese el nombre del jugador: Moises Caicedo
Ingrese la posicion de campo del jugador: Mediocentro
Ingrese la edad del jugador: 19
Ingrese la estatura del jugador: 1,88
Desea ingresar otro jugador (S/N)
S
Ingrese el nombre del jugador: Angel Mena
Ingrese la posicion de campo del jugador: Delantero
Ingrese la edad del jugador: 32
Ingrese la estatura del jugador: 1,75
Desea ingresar otro jugador (S/N)
S
Ingrese el nombre del jugador: Michael Estrada
Ingrese la posicion de campo del jugador: Delantero
Ingrese la edad del jugador: 27
Ingrese la estatura del jugador: 1,93
Desea ingresar otro jugador (S/N)
N

Lista de jugadores:
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga} -Defensa-, edad 24, estatura 1.85
3. Moises Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Angel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93

Promedio de edades: 26.8
Promedio de estaturas: 1.8719999999999999
BUILD SUCCESSFUL (total time: 2 minutes 30 seconds)
 */