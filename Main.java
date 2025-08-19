package MIERCOLES_JAVA;
import MARTES_02_JAVA.Ejercicios;
import MARTES_02_JAVA.Metodos;
import MARTES_JAVA.ClaseMartes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

/*      Scanner scan = new Scanner(System.in);
        System.out.println("Digite la distancia en metros");
        double metros = scan.nextDouble();
        scan.nextLine();
        System.out.println("Digite el peso en kilogramos");
        double kilogramos = scan.nextDouble();
        scan.nextLine();
        System.out.println("Digite la temperatura en celsius");
        double celsius = scan.nextDouble();
        scan.nextLine();
        double centimetros = Math.round(Ejercicios.conversorMetros(metros) * 100.0) / 100.0;;
        double libras = Ejercicios.conversorKilogramos(kilogramos);
        double fahrenheit = Ejercicios.conversorCelsius(celsius);
        String texto =
            "=== SISTEMA DE CONVERSIÓN ===\n" +
            String.format("%.2f", metros) + " metros = " + String.format("%.2f", centimetros) + " centímetros\n" +
            String.format("%.2f", kilogramos) + " kilogramos = " + String.format("%.2f", libras) + " libras\n" +
            String.format("%.2f", celsius) + "°C = " + String.format("%.2f", fahrenheit) + "°F";
        System.out.println(texto);*/

        Scanner scan = new Scanner(System.in);
        System.out.println("Ingrese la primera nota");
        double nota1 = scan.nextDouble();
        scan.nextLine();
        System.out.println("Ingrese la segunda nota");
        double nota2 = scan.nextDouble();
        scan.nextLine();
        System.out.println("Ingrese la tercera nota");
        double nota3 = scan.nextDouble();
        scan.nextLine();
        System.out.println("Ingrese su nombre");
        String nombre = scan.nextLine();
        System.out.println("Ingrese su apellido");
        String apellido = scan.nextLine();
        double notaSumada = nota1 + nota2 + nota3;
        double promedio = Ejercicios.promedioNotas(nota1, nota2, nota3);
        String calificacion = Ejercicios.letraCalificacion(promedio);
        String estado = Ejercicios.estadoCalificacion(promedio);
        String texto =
                "=== REPORTE DE ESTUDIANTE ===" +
                        "\nEstudiante: " + apellido.toUpperCase() + ", " + nombre +
                        "\nUsuario: " + nombre.toLowerCase() + "." + apellido.toLowerCase() +
                        "\nCalificaciones: " + nota1 + ", " + nota2 + ", " + nota3 +
                        "\nPromedio: " + String.format("%.2f", promedio) +
                        "\nCalificación: " + calificacion +
                        "\nEstado: " + estado;
        System.out.println(texto);
    }
}
