package controlador;

import modelo.Curso;
import java.util.ArrayList;
import java.util.List;

public class CursoController {
    private List<Curso> cursos;
    
    public CursoController() {
        cursos = new ArrayList<>();
        cargarCursosDemo();
    }
    
    private void cargarCursosDemo() {
        cursos.add(new Curso("CS101", "CS101", "Sistemas de Base de Datos", "Lun/Mie 9:00-10:30", "Sala 101"));
        cursos.add(new Curso("CS102", "CS102", "Cálculo I", "Mar/Jue 11:00-12:30", "Sala 102"));
        cursos.add(new Curso("CS103", "CS103", "Introducción a CS", "Lun/Vie 14:00-15:30", "Sala 103"));
    }
    
    // CREATE
    public boolean crearCurso(String codigo, String nombre, String horario, String aula, String profesorId) {
        // Verificar si ya existe
        for (Curso c : cursos) {
            if (c.getCodigo().equals(codigo)) {
                return false;
            }
        }
        
        Curso nuevo = new Curso(codigo, codigo, nombre, horario, aula);
        nuevo.setProfesorId(profesorId);
        cursos.add(nuevo);
        return true;
    }
    
    // READ
    public List<Curso> obtenerTodosCursos() {
        return new ArrayList<>(cursos);
    }
    
    public Curso obtenerCursoPorId(String id) {
        return cursos.stream()
            .filter(c -> c.getId().equals(id))
            .findFirst()
            .orElse(null);
    }
    
    public Curso obtenerCursoPorCodigo(String codigo) {
        return cursos.stream()
            .filter(c -> c.getCodigo().equals(codigo))
            .findFirst()
            .orElse(null);
    }
    
    // UPDATE
    public boolean actualizarCurso(String id, String codigo, String nombre, String horario, String aula, String profesorId) {
        for (int i = 0; i < cursos.size(); i++) {
            if (cursos.get(i).getId().equals(id)) {
                // Verificar si el nuevo código ya existe en otro curso
                if (!cursos.get(i).getCodigo().equals(codigo)) {
                    for (Curso c : cursos) {
                        if (c.getCodigo().equals(codigo) && !c.getId().equals(id)) {
                            return false;
                        }
                    }
                }
                
                Curso actualizado = new Curso(id, codigo, nombre, horario, aula);
                actualizado.setProfesorId(profesorId);
                cursos.set(i, actualizado);
                return true;
            }
        }
        return false;
    }
    
    // DELETE
    public boolean eliminarCurso(String id) {
        return cursos.removeIf(c -> c.getId().equals(id));
    }
    
    // Métodos adicionales
    public List<Curso> buscarCursos(String criterio) {
        List<Curso> resultados = new ArrayList<>();
        String criterioLower = criterio.toLowerCase();
        
        for (Curso c : cursos) {
            if (c.getNombre().toLowerCase().contains(criterioLower) ||
                c.getCodigo().toLowerCase().contains(criterioLower) ||
                c.getHorario().toLowerCase().contains(criterioLower)) {
                resultados.add(c);
            }
        }
        
        return resultados;
    }
    
    public int contarCursos() {
        return cursos.size();
    }
}