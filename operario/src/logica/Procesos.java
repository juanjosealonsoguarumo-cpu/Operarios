package logica;

import modelo.Operario;

/**
 * REGLAS DE NEGOCIO:
 * 1. Sueldo < 500 Y antigüedad >= 10 años  -> Aumento del 20%
 * 2. Sueldo < 500 Y antigüedad <  10 años -> Aumento del  5%
 * 3. Sueldo >= 500 -> Sin cambios  (0%)
 **/
public class Procesos implements ISalarioCalculator {

    private static final double SUELDO_LIMITE = 500.0;
    private static final int ANTIGUEDAD_LIMITE = 10;
    private static final double PORCENTAJE_ALTO = 20.0;
    private static final double PORCENTAJE_BAJO = 5.0;

    @Override
    public void calcularSueldoNuevo(Operario operario) {
        double sueldoActual = operario.getSueldoActual();
        int    antiguedad   = operario.getAntiguedad();

        double porcentaje;

        if (sueldoActual < SUELDO_LIMITE) {
            if (antiguedad >= ANTIGUEDAD_LIMITE) {
                porcentaje = PORCENTAJE_ALTO;// Regla 1: 20%
            } else {
                porcentaje = PORCENTAJE_BAJO;// Regla 2: 5%
            }
        } else {
            porcentaje = 0.0; // Regla 3: sin aumento
        }

        double incremento   = sueldoActual * (porcentaje / 100.0);
        double sueldoNuevo  = sueldoActual + incremento;

        // Modificación por referencia: el objeto en la ventana también se actualiza
        operario.setAumento(porcentaje);
        operario.setSueldoNuevo(sueldoNuevo);

        System.out.println("[Procesos] Cálculo completado → " + operario);
    }
}
