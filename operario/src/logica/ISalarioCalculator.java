package logica;

import modelo.Operario;

/**
 * Interfaz para el cálculo de salario.
 * Principio SOLID: Dependency Inversion - Controlador depende de abstracción, no implementación.
 * Principio SOLID: Interface Segregation - Solo define la operación de cálculo.
 */
public interface ISalarioCalculator {

    /**
     * Aplica las reglas de negocio al operario y actualiza sueldoNuevo y aumento.
     * Trabaja por referencia: modifica el mismo objeto recibido.
     * @param operario El objeto Operario con sueldoActual y antiguedad ya establecidos.
     */
    void calcularSueldoNuevo(Operario operario);
}
