package controlador;

import modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

public class ProfesorController {
    private List<Usuario> profesores;
    
    public ProfesorController() {
        profesores = new ArrayList<>();
        cargarProfesoresDemo();
    }
    
    private void cargarProfesoresDemo() {
        profesores.add(new Usuario("P001", "Prof. Anderson", "anderson@academico.edu", "profesor"));
        profesores.add(new Usuario("P002", "Prof. Martínez", "martinez@academico.edu", "profesor"));
        profesores.add(new Usuario("P003", "Prof. Rodríguez", "rodriguez@academico.edu", "profesor"));
    }
    
    // CREATE
    public boolean crearProfesor(String nombre, String email) {
        // Verificar si ya existe
        for (Usuario p : profesores) {
            if (p.getEmail().equals(email)) {
                return false;
            }
        }
        
        String nuevoId = "P" + String.format("%03d", profesores.size() + 1);
        Usuario nuevo = new Usuario(nuevoId, nombre, email, "profesor");
        profesores.add(nuevo);
        return true;
    }
    
    // READ
    public List<Usuario> obtenerTodosProfesores() {
        return new ArrayList<>(profesores);
    }
    
    public Usuario obtenerProfesorPorId(String id) {
        return profesores.stream()
            .filter(p -> p.getId().equals(id))
            .findFirst()
            .orElse(null);
    }
    
    // UPDATE
    public boolean actualizarProfesor(String id, String nombre, String email) {
        for (int i = 0; i < profesores.size(); i++) {
            if (profesores.get(i).getId().equals(id)) {
                // Verificar si el nuevo email ya existe en otro profesor
                if (!profesores.get(i).getEmail().equals(email)) {
                    for (Usuario p : profesores) {
                        if (p.getEmail().equals(email) && !p.getId().equals(id)) {
                            return false;
                        }
                    }
                }
                
                Usuario actualizado = new Usuario(id, nombre, email, "profesor");
                profesores.set(i, actualizado);
                return true;
            }
        }
        return false;
    }
    
    // DELETE
    public boolean eliminarProfesor(String id) {
        return profesores.removeIf(p -> p.getId().equals(id));
    }
    
    // Métodos adicionales
    public List<Usuario> buscarProfesores(String criterio) {
        List<Usuario> resultados = new ArrayList<>();
        String criterioLower = criterio.toLowerCase();
        
        for (Usuario p : profesores) {
            if (p.getNombre().toLowerCase().contains(criterioLower) ||
                p.getEmail().toLowerCase().contains(criterioLower)) {
                resultados.add(p);
            }
        }
        
        return resultados;
    }
}