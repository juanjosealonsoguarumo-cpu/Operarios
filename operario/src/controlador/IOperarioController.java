package controlador;

import modelo.Operario;
import java.util.Collection;

/**
 * Interfaz del Controlador MVC.
 * Principio SOLID: Dependency Inversion - La Vista depende de esta abstracción.
 * Principio SOLID: Interface Segregation - Operaciones propias del controlador de operarios.
 *
 * El Controlador es el "puente" entre Vista, Lógica y Datos.
 */
public interface IOperarioController {

    /**
     * Procesa el registro de un nuevo operario:
     * 1. Calcula el sueldo nuevo (lógica)
     * 2. Guarda en el modelo de datos
     * @return Operario con sueldoNuevo calculado, o null si ya existía.
     */
    Operario registrar(String documento, String nombre, double sueldoActual, int antiguedad);

    /**
     * Busca un operario por documento.
     * @return Operario encontrado o null.
     */
    Operario consultar(String documento);

    /**
     * Actualiza un operario existente recalculando el sueldo.
     * @return Operario actualizado o null si no existe.
     */
    Operario actualizar(String documento, String nombre, double sueldoActual, int antiguedad);

    /**
     * Elimina un operario por documento.
     * @return true si fue eliminado, false si no existía.
     */
    boolean eliminar(String documento);

    /**
     * Lista todos los operarios registrados.
     */
    Collection<Operario> listarTodos();
}
