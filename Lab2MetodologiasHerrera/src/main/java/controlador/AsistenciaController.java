package controlador;

import modelo.Asistencia;
import modelo.Estudiante;
import java.util.*;

public class AsistenciaController {
    private List<Asistencia> registrosAsistencia;
    private List<Estudiante> estudiantes;
    
    public AsistenciaController() {
        registrosAsistencia = new ArrayList<>();
        estudiantes = new ArrayList<>();
        cargarEstudiantesDemo();
    }
    
    private void cargarEstudiantesDemo() {
        estudiantes.add(new Estudiante("S001", "2023001", "Juan Pérez", "juan@email.com"));
        estudiantes.add(new Estudiante("S002", "2023002", "María García", "maria@email.com"));
        estudiantes.add(new Estudiante("S003", "2023003", "Carlos López", "carlos@email.com"));
        estudiantes.add(new Estudiante("S004", "2023004", "Ana Martínez", "ana@email.com"));
        estudiantes.get(3).setStatus("inactive");
    }
    
    public List<Estudiante> obtenerTodosEstudiantes() {
        return new ArrayList<>(estudiantes);
    }
    
    public void registrarAsistencia(String cursoId, Map<String, String> asistencias) {
        Date fecha = new Date();
        
        for (Map.Entry<String, String> entry : asistencias.entrySet()) {
            Asistencia asistencia = new Asistencia(
                cursoId,
                entry.getKey(),
                fecha,
                entry.getValue()
            );
            registrosAsistencia.add(asistencia);
        }
    }
    
    public Map<String, String> obtenerAsistenciaPorCurso(String cursoId) {
        Map<String, String> resultado = new HashMap<>();
        
        for (Asistencia a : registrosAsistencia) {
            if (a.getCursoId().equals(cursoId)) {
                resultado.put(a.getEstudianteId(), a.getEstado());
            }
        }
        
        return resultado;
    }
    
    public double calcularPorcentajeAsistencia(String estudianteId) {
        long total = registrosAsistencia.stream()
            .filter(a -> a.getEstudianteId().equals(estudianteId))
            .count();
        
        long presentes = registrosAsistencia.stream()
            .filter(a -> a.getEstudianteId().equals(estudianteId) && "present".equals(a.getEstado()))
            .count();
        
        return total > 0 ? (presentes * 100.0) / total : 0.0;
    }
}