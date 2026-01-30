package controlador;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.Map;

public class AsistenciaControllerTest {
    
    @Test
    void obtenerTodosEstudiantes_debe_retornar_lista_no_vacia() {
        AsistenciaController controller = new AsistenciaController();
        var estudiantes = controller.obtenerTodosEstudiantes();
        assertFalse(estudiantes.isEmpty());
        assertEquals(4, estudiantes.size());
    }
    
    @Test
    void registrarAsistencia_debe_guardar_correctamente() {
        AsistenciaController controller = new AsistenciaController();
        Map<String, String> asistencias = new HashMap<>();
        asistencias.put("S001", "present");
        asistencias.put("S002", "late");
        asistencias.put("S003", "absent");
        
        controller.registrarAsistencia("CS101", asistencias);
        
        var resultado = controller.obtenerAsistenciaPorCurso("CS101");
        assertEquals(3, resultado.size());
        assertEquals("present", resultado.get("S001"));
        assertEquals("late", resultado.get("S002"));
    }
    
    @Test
    void calcularPorcentajeAsistencia_debe_ser_cero_sin_registros() {
        AsistenciaController controller = new AsistenciaController();
        double porcentaje = controller.calcularPorcentajeAsistencia("S001");
        assertEquals(0.0, porcentaje, 0.001);
    }
    
    @Test
    void calcularPorcentajeAsistencia_debe_calcular_correctamente() {
        AsistenciaController controller = new AsistenciaController();
        Map<String, String> asistencias = new HashMap<>();
        asistencias.put("S001", "present");
        asistencias.put("S001", "present"); // Segundo registro
        asistencias.put("S001", "absent");  // Tercer registro
        
        controller.registrarAsistencia("CS101", asistencias);
        
        double porcentaje = controller.calcularPorcentajeAsistencia("S001");
        assertEquals(66.666, porcentaje, 0.001); // 2 de 3 = 66.66%
    }
}