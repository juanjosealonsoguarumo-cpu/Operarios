package datos;

import modelo.Operario;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Implementación del repositorio usando HashMap (persistencia en sesión).
 * Principio SOLID: Single Responsibility - Solo gestiona el almacenamiento.
 * Principio SOLID: Open/Closed - Implementa la interfaz, reemplazable por BD sin cambiar otras capas.
 */
public class ModeloDatos implements IOperarioRepository {

    // Clave: documento del operario | Valor: objeto Operario completo
    private final Map<String, Operario> mapaOperarios;

    public ModeloDatos() {
        this.mapaOperarios = new HashMap<>();
    }

    @Override
    public boolean registrar(Operario operario) {
        if (mapaOperarios.containsKey(operario.getDocumento())) {
            return false; // Ya existe
        }
        mapaOperarios.put(operario.getDocumento(), operario);
        System.out.println("[ModeloDatos] Registrado: " + operario);
        return true;
    }

    @Override
    public Operario consultar(String documento) {
        return mapaOperarios.get(documento); // null si no existe
    }

    @Override
    public boolean actualizar(Operario operario) {
        if (!mapaOperarios.containsKey(operario.getDocumento())) {
            return false;
        }
        mapaOperarios.put(operario.getDocumento(), operario);
        System.out.println("[ModeloDatos] Actualizado: " + operario);
        return true;
    }

    @Override
    public boolean eliminar(String documento) {
        if (!mapaOperarios.containsKey(documento)) {
            return false;
        }
        mapaOperarios.remove(documento);
        System.out.println("[ModeloDatos] Eliminado documento: " + documento);
        return true;
    }

    @Override
    public Collection<Operario> listarTodos() {
        System.out.println("\n===== LISTA DE OPERARIOS REGISTRADOS =====");
        mapaOperarios.values().forEach(System.out::println);
        System.out.println("==========================================\n");
        return mapaOperarios.values();
    }
}
