package controlador;

import datos.IOperarioRepository;
import logica.ISalarioCalculator;
import modelo.Operario;
import java.util.Collection;

/**
 * Controlador MVC - Coordina Vista, Lógica y Datos.
 * Principio SOLID: Single Responsibility - Solo coordina el flujo.
 * Principio SOLID: Dependency Inversion - Recibe interfaces, no implementaciones concretas.
 *
 * FLUJO:
 * Vista → Controlador → Lógica (calcula) → Datos (persiste) → Controlador → Vista (muestra)
 */
public class OperarioController implements IOperarioController {

    private final ISalarioCalculator  calculador;
    private final IOperarioRepository repositorio;

    /**
     * Inyección de dependencias por constructor.
     * Principio SOLID: Dependency Inversion aplicado.
     */
    public OperarioController(ISalarioCalculator calculador, IOperarioRepository repositorio) {
        this.calculador  = calculador;
        this.repositorio = repositorio;
    }

    @Override
    public Operario registrar(String documento, String nombre, double sueldoActual, int antiguedad) {
        Operario operario = new Operario(documento, nombre, sueldoActual, antiguedad);

        // 1. Calcular sueldo (lógica de negocio)
        calculador.calcularSueldoNuevo(operario);

        // 2. Intentar persistir
        boolean guardado = repositorio.registrar(operario);

        return guardado ? operario : null; // null = ya existía
    }

    @Override
    public Operario consultar(String documento) {
        return repositorio.consultar(documento);
    }

    @Override
    public Operario actualizar(String documento, String nombre, double sueldoActual, int antiguedad) {
        Operario operario = new Operario(documento, nombre, sueldoActual, antiguedad);
        calculador.calcularSueldoNuevo(operario);
        boolean actualizado = repositorio.actualizar(operario);
        return actualizado ? operario : null;
    }

    @Override
    public boolean eliminar(String documento) {
        return repositorio.eliminar(documento);
    }

    @Override
    public Collection<Operario> listarTodos() {
        return repositorio.listarTodos();
    }
}
