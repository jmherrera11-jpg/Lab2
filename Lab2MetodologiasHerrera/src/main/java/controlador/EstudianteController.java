package controlador;

import modelo.Estudiante;
import java.util.ArrayList;
import java.util.List;

public class EstudianteController {
    private List<Estudiante> estudiantes;
    
    public EstudianteController() {
        estudiantes = new ArrayList<>();
        cargarEstudiantesDemo();
    }
    
    private void cargarEstudiantesDemo() {
        estudiantes.add(new Estudiante("S001", "2023001", "Juan Pérez", "juan@email.com"));
        estudiantes.add(new Estudiante("S002", "2023002", "María García", "maria@email.com"));
        estudiantes.add(new Estudiante("S003", "2023003", "Carlos López", "carlos@email.com"));
        estudiantes.add(new Estudiante("S004", "2023004", "Ana Martínez", "ana@email.com"));
        estudiantes.get(3).setStatus("active");
    }
    
    // CREATE
    public boolean crearEstudiante(String numeroEstudiante, String nombre, String email) {
        // Verificar si ya existe
        for (Estudiante e : estudiantes) {
            if (e.getNumeroEstudiante().equals(numeroEstudiante)) {
                return false;
            }
        }
        
        String nuevoId = "S" + String.format("%03d", estudiantes.size() + 1);
        Estudiante nuevo = new Estudiante(nuevoId, numeroEstudiante, nombre, email);
        nuevo.setStatus("active");
        estudiantes.add(nuevo);
        return true;
    }
    
    // READ
    public List<Estudiante> obtenerTodosEstudiantes() {
        return new ArrayList<>(estudiantes);
    }
    
    public Estudiante obtenerEstudiantePorId(String id) {
        return estudiantes.stream()
            .filter(e -> e.getId().equals(id))
            .findFirst()
            .orElse(null);
    }
    
    public Estudiante obtenerEstudiantePorNumero(String numero) {
        return estudiantes.stream()
            .filter(e -> e.getNumeroEstudiante().equals(numero))
            .findFirst()
            .orElse(null);
    }
    
    // UPDATE
    public boolean actualizarEstudiante(String id, String numeroEstudiante, String nombre, String email, String status) {
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getId().equals(id)) {
                // Verificar si el nuevo número ya existe en otro estudiante
                if (!estudiantes.get(i).getNumeroEstudiante().equals(numeroEstudiante)) {
                    for (Estudiante e : estudiantes) {
                        if (e.getNumeroEstudiante().equals(numeroEstudiante) && !e.getId().equals(id)) {
                            return false;
                        }
                    }
                }
                
                Estudiante actualizado = new Estudiante(id, numeroEstudiante, nombre, email);
                actualizado.setStatus(status);
                estudiantes.set(i, actualizado);
                return true;
            }
        }
        return false;
    }
    
    // DELETE
    public boolean eliminarEstudiante(String id) {
        return estudiantes.removeIf(e -> e.getId().equals(id));
    }
    
    // Métodos adicionales
    public List<Estudiante> buscarEstudiantes(String criterio) {
        List<Estudiante> resultados = new ArrayList<>();
        String criterioLower = criterio.toLowerCase();
        
        for (Estudiante e : estudiantes) {
            if (e.getNombre().toLowerCase().contains(criterioLower) ||
                e.getNumeroEstudiante().contains(criterio) ||
                e.getEmail().toLowerCase().contains(criterioLower)) {
                resultados.add(e);
            }
        }
        
        return resultados;
    }
    
    public int contarEstudiantesActivos() {
        return (int) estudiantes.stream()
            .filter(e -> "activo".equals(e.getStatus()))
            .count();
    }
    
    public int contarEstudiantesInactivos() {
        return (int) estudiantes.stream()
            .filter(e -> "inactivo".equals(e.getStatus()))
            .count();
    }
}