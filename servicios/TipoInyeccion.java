package co.edu.poli.actividad3.servicios;

import co.edu.poli.actividad3.model.*;

/**
 * Clase que extiende MedicamentoInyectado para agregar funcionalidad específica
 * relacionada con tipos de inyección.
 * 
 * @author Fabian Galindo Rojas
 */
public class TipoInyeccion extends MedicamentoInyectado {

    public TipoInyeccion(double peso, Proveedor proveedor, String aplicacion, boolean esVencido, String serial,
                         String tamano, double medida, String estado, Formula formula, String etiqueta, int dosis,
                         String cliente, Pais pais, Categoria categoria, Presentacion[] presentacion, int anioCreacion,
                         String tipoAplicacion, String tipoJeringa) {
        super(peso, proveedor, aplicacion, esVencido, serial, tamano, medida, estado, formula, etiqueta, dosis,
              cliente, pais, categoria, presentacion, anioCreacion, tipoAplicacion, tipoJeringa);
    }

    /**
     * Genera un reporte con los detalles de aplicación del medicamento inyectado.
     * 
     * @return String con el reporte de aplicación
     */
    public String generarReporteAplicacion() {
        return "Reporte de Aplicación:\n" +
               "- Cliente: " + getCliente() + "\n" +
               "- Dosis: " + getDosis() + " mg\n" +
               "- Aplicación: " + getTipoAplicacion() + "\n" +
               "- Jeringa: " + getTipoJeringa() + "\n" +
               "- Estado: " + getEstado();
    }

    /**
     * Determina si el medicamento requiere refrigeración según ciertas condiciones.
     * 
     * @return true si requiere refrigeración; false en caso contrario
     */
    public boolean requiereRefrigeracion() {
        // Simulación lógica: si el estado es "líquido" y se aplica por vía intravenosa
        return getEstado().equalsIgnoreCase("líquido") && getTipoAplicacion().equalsIgnoreCase("intravenosa");
    }
}