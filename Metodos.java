public class Ejercicios {
    static public double conversorMetros(double metros) {
        double centimetros = metros * 100;
        return centimetros;
    }
    static public double conversorKilogramos(double kilogramos) {
        double libras = kilogramos * 2.20462;
        return libras;
    }
    static public double conversorCelsius(double celsius) {
        double fahrenheit = celsius * 9/5 + 32;
        return fahrenheit;
    }

    // Ejercicio 2
    static public double promedioNotas(double nota1, double nota2, double nota3) {
        return (nota1 + nota2 + nota3) / 3;
    }
    static public String letraCalificacion(double promedio) {
        String notaLetra = "P";
        if (promedio > 89 && promedio < 101) {
            notaLetra = "A";
        } else if (promedio > 79 && promedio < 90) {
            notaLetra = "B";
        } else if (promedio > 69 && promedio < 80) {
            notaLetra = "C";
        } else if (promedio > 59 && promedio < 70) {
            notaLetra = "D";
        } else if (promedio >= 0 && promedio < 60) {
            notaLetra = "F";
        } else {
            notaLetra = "Digistaste una nota incorrecta";
        }


        return notaLetra;
    }

    static public String estadoCalificacion(double promedio) {

        String estado = "REPROBADO";
        if (promedio > 69 && promedio < 101) {
            estado = "APROBADO";
        } else {
            estado = "REPROBADO";
        }

        return estado;
    }

/*    static public String reporte(double nota1, double nota2, double nota3, double promedio) {

    }*/
}
