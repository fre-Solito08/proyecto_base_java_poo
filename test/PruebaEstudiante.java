package test;

import src.Estudiante;

/**
 * Plantilla de prueba unitaria basica (Estudiante 7).
 * Ejecutar con: javac -d out src/*.java test/*.java && java -cp out test.PruebaEstudiante
 */
public class PruebaEstudiante {
    public static void main(String[] args) {
        Estudiante est1 = new Estudiante("1711111111", "Maria Lopez", 16.5);
        Estudiante est2 = new Estudiante("1722222222", "Juan Perez", 11.0);

        System.out.println("Prueba 1 (Nota 16.5 >= 14): " + (est1.getNotaFinal() >= 14.0 ? "APROBADO (OK)" : "ERROR"));
        System.out.println("Prueba 2 (Nota 11.0 < 14): " + (est2.getNotaFinal() < 14.0 ? "REPROBADO (OK)" : "ERROR"));
    }
}
