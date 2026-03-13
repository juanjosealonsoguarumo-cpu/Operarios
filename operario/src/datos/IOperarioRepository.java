package datos;

import modelo.Operario;
import java.util.Collection;

/**
 * Interfaz del repositorio de Operarios.
 * Principio SOLID: Dependency Inversion - Las capas superiores dependen de esta abstracción.
 * Principio SOLID: Interface Segregation - Define solo operaciones de datos (CRUD).
 */
public interface IOperarioRepository {

    boolean registrar(Operario operario);

    /**
     * Busca un operario por documento. Retorna null si no existe.
     */
    Operario consultar(String documento);

    /**
     * Actualiza los datos de un operario existente. Retorna true si fue exitoso.
     */
    boolean actualizar(Operario operario);

    /**
     * Elimina un operario por documento. Retorna true si fue exitoso.
     */
    boolean eliminar(String documento);

    /**
     * Retorna todos los operarios registrados.
     */
    Collection<Operario> listarTodos();
}
