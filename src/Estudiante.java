package src;

/**
 * Clase base que representa a un estudiante universitario.
 * Aplica el principio de encapsulamiento (atributos privados y metodos publicos).
 */
public class Estudiante {
    private String cedula;
    private String nombre;
    private double notaFinal;

    public Estudiante() {
        this.cedula = "";
        this.nombre = "Sin nombre";
        this.notaFinal = 0.0;
    }

    public Estudiante(String cedula, String nombre, double notaFinal) {
        this.cedula = cedula;
        this.nombre = nombre;
        setNotaFinal(notaFinal);
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        if (notaFinal >= 0.0 && notaFinal <= 20.0) {
            this.notaFinal = notaFinal;
        } else {
            this.notaFinal = 0.0;
        }
    }

    public boolean estaAprobado() {
        return this.notaFinal >= 14.0;
    }
    // Debe retornar true si notaFinal >= 14.0, caso contrario false.

    public String mostrarInformacion() {
        return "Cedula: " + cedula + " | Nombre: " + nombre + " | Nota: " + notaFinal;
    }
}
