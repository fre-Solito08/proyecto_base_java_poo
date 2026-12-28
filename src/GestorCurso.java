package src;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase gestora que administra una coleccion de objetos Estudiante en memoria.
 */
public class GestorCurso {
    private String nombreCurso;
    private List<Estudiante> estudiantes;

    public GestorCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
        this.estudiantes = new ArrayList<>();
        this.estudiantes.add(new Estudiante("1710000001", "Ana Perez", 17.5));
        this.estudiantes.add(new Estudiante("1710000002", "Carlos Gomez", 12.0));
        this.estudiantes.add(new Estudiante("1710000003", "Luis Andrade", 15.0));
    }

    public void agregarEstudiante(Estudiante estudiante) {
        if (estudiante != null) {
            this.estudiantes.add(estudiante);
        }
    }

    public List<Estudiante> obtenerTodos() {
        return this.estudiantes;
    }

    // TODO (Estudiante 3 - OpenAI Codex): Implementar calcularPromedioGeneral() usando bucle for tradicional.
    // TODO (Estudiante 5 - OpenCode): Refactorizar busqueda de estudiante por cedula en metodo privado.
    // TODO (Estudiante 6 - Antigravity + AGENTS.md): Implementar obtenerReprobados() respetando reglas del curso.
}
