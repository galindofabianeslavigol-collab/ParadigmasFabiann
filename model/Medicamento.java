package co.edu.poli.actividad3.model;

import java.time.Year;
import java.util.Arrays;
import java.io.Serializable;

/**
 * Clase abstracta que representa un medicamento genérico dentro del sistema.
 * Esta clase sirve como base para tipos específicos de medicamentos, como orales o inyectados.
 * 
 * Contiene información común como peso, proveedor, aplicación, serial único, país, categoría,
 * presentaciones, entre otros atributos clínicos.
 * 
 * @author Fabian
 */
public abstract class Medicamento implements Serializable {

    private static final long serialVersionUID = 1L;

    private double peso;
    private Proveedor proveedor;
    private String aplicacion;
    private boolean esVencido;

    /** Identificador único del medicamento (ahora modificable si es necesario) */
    private String serial;

    private String tamano;
    private double medida;
    private String estado;
    private Formula formula;
    private String etiqueta;
    private int dosis;
    private String cliente;
    private Pais pais;
    private Categoria categoria;
    private Presentacion[] presentacion;
    private int anioCreacion;

    /**
     * Método que no se puede sobreescribir.
     * Calcula una dosis genérica basada en el peso del paciente.
     * 
     * @param pesoPaciente peso del paciente para el cálculo de dosis
     * @return dosis calculada como pesoPaciente * 0.2
     */
    public final double obtenerDosis(double pesoPaciente) {
        return pesoPaciente * 0.2;
    }

    /** Constructor vacío que inicializa el serial con una cadena vacía */
    public Medicamento() {
        this.serial = "";
    }

    /**
     * Constructor completo para inicializar todos los atributos del medicamento.
     * 
     * @param peso peso del medicamento
     * @param proveedor proveedor del medicamento
     * @param aplicacion forma de aplicación del medicamento
     * @param esVencido indica si el medicamento está vencido
     * @param serial identificador único del medicamento
     * @param tamano tamaño del medicamento
     * @param medida medida asociada al medicamento
     * @param estado estado del medicamento
     * @param formula fórmula química o composición
     * @param etiqueta etiqueta del medicamento
     * @param dosis dosis recomendada
     * @param cliente cliente asociado
     * @param pais país de origen
     * @param categoria categoría del medicamento
     * @param presentacion arreglo de presentaciones del medicamento
     * @param anioCreacion año de creación o fabricación
     */
    public Medicamento(double peso, Proveedor proveedor, String aplicacion, boolean esVencido, String serial,
                       String tamano, double medida, String estado, Formula formula, String etiqueta, int dosis,
                       String cliente, Pais pais, Categoria categoria, Presentacion[] presentacion, int anioCreacion) {
        this.peso = peso;
        this.proveedor = proveedor;
        this.aplicacion = aplicacion;
        this.esVencido = esVencido;
        this.serial = serial;
        this.tamano = tamano;
        this.medida = medida;
        this.estado = estado;
        this.formula = formula;
        this.etiqueta = etiqueta;
        this.dosis = dosis;
        this.cliente = cliente;
        this.pais = pais;
        this.categoria = categoria;
        this.presentacion = presentacion;
        this.anioCreacion = anioCreacion;
    }

    /**
     * Calcula la edad actual del medicamento desde su creación hasta el año actual.
     * 
     * @return edad en años desde la creación
     */
    public int getEdadActual() {
        int anioActual = Year.now().getValue();
        return anioActual - anioCreacion;
    }

    // Getters y Setters con JavaDoc

    /** 
     * Obtiene el peso del medicamento.
     * @return peso actual
     */
    public double getPeso() { return peso; }

    /**
     * Establece el peso del medicamento.
     * @param peso nuevo peso
     */
    public void setPeso(double peso) { this.peso = peso; }

    /**
     * Obtiene el proveedor del medicamento.
     * @return proveedor actual
     */
    public Proveedor getProveedor() { return proveedor; }

    /**
     * Establece el proveedor del medicamento.
     * @param proveedor nuevo proveedor
     */
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }

    /**
     * Obtiene la forma de aplicación del medicamento.
     * @return aplicación actual
     */
    public String getAplicacion() { return aplicacion; }

    /**
     * Establece la forma de aplicación del medicamento.
     * @param aplicacion nueva forma de aplicación
     */
    public void setAplicacion(String aplicacion) { this.aplicacion = aplicacion; }

    /**
     * Indica si el medicamento está vencido.
     * @return true si está vencido, false en caso contrario
     */
    public boolean isEsVencido() { return esVencido; }

    /**
     * Establece el estado de vencimiento del medicamento.
     * @param esVencido nuevo estado de vencimiento
     */
    public void setEsVencido(boolean esVencido) { this.esVencido = esVencido; }

    /**
     * Obtiene el serial identificador del medicamento.
     * @return serial actual
     */
    public String getSerial() { return serial; }

    /**
     * Establece el serial identificador del medicamento.
     * @param serial nuevo serial
     */
    public void setSerial(String serial) { this.serial = serial; }

    /**
     * Obtiene el tamaño del medicamento.
     * @return tamaño actual
     */
    public String getTamano() { return tamano; }

    /**
     * Establece el tamaño del medicamento.
     * @param tamano nuevo tamaño
     */
    public void setTamano(String tamano) { this.tamano = tamano; }

    /**
     * Obtiene la medida del medicamento.
     * @return medida actual
     */
    public double getMedida() { return medida; }

    /**
     * Establece la medida del medicamento.
     * @param medida nueva medida
     */
    public void setMedida(double medida) { this.medida = medida; }

    /**
     * Obtiene el estado del medicamento.
     * @return estado actual
     */
    public String getEstado() { return estado; }

    /**
     * Establece el estado del medicamento.
     * @param estado nuevo estado
     */
    public void setEstado(String estado) { this.estado = estado; }

    /**
     * Obtiene la fórmula del medicamento.
     * @return fórmula actual
     */
    public Formula getFormula() { return formula; }

    /**
     * Establece la fórmula del medicamento.
     * @param formula nueva fórmula
     */
    public void setFormula(Formula formula) { this.formula = formula; }

    /**
     * Obtiene la etiqueta del medicamento.
     * @return etiqueta actual
     */
    public String getEtiqueta() { return etiqueta; }

    /**
     * Establece la etiqueta del medicamento.
     * @param etiqueta nueva etiqueta
     */
    public void setEtiqueta(String etiqueta) { this.etiqueta = etiqueta; }

    /**
     * Obtiene la dosis recomendada del medicamento.
     * @return dosis actual
     */
    public int getDosis() { return dosis; }

    /**
     * Establece la dosis recomendada del medicamento.
     * @param dosis nueva dosis
     */
    public void setDosis(int dosis) { this.dosis = dosis; }

    /**
     * Obtiene el cliente asociado al medicamento.
     * @return cliente actual
     */
    public String getCliente() { return cliente; }

    /**
     * Establece el cliente asociado al medicamento.
     * @param cliente nuevo cliente
     */
    public void setCliente(String cliente) { this.cliente = cliente; }

    /**
     * Obtiene el país de origen del medicamento.
     * @return país actual
     */
    public Pais getPais() { return pais; }

    /**
     * Establece el país de origen del medicamento.
     * @param pais nuevo país
     */
    public void setPais(Pais pais) { this.pais = pais; }

    /**
     * Obtiene la categoría del medicamento.
     * @return categoría actual
     */
    public Categoria getCategoria() { return categoria; }

    /**
     * Establece la categoría del medicamento.
     * @param categoria nueva categoría
     */
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    /**
     * Obtiene las presentaciones disponibles del medicamento.
     * @return arreglo de presentaciones
     */
    public Presentacion[] getPresentacion() { return presentacion; }

    /**
     * Establece las presentaciones disponibles del medicamento.
     * @param presentacion nuevo arreglo de presentaciones
     */
    public void setPresentacion(Presentacion[] presentacion) { this.presentacion = presentacion; }

    /**
     * Obtiene el año de creación o fabricación del medicamento.
     * @return año de creación
     */
    public int getAnioCreacion() { return anioCreacion; }

    /**
     * Establece el año de creación o fabricación del medicamento.
     * @param anioCreacion nuevo año de creación
     */
    public void setAnioCreacion(int anioCreacion) { this.anioCreacion = anioCreacion; }

    /**
     * Proporciona una descripción básica de la forma de aplicación del medicamento.
     * 
     * @return descripción básica de aplicación
     */
    public String descripcionAplicacion() {
        return "Aplicación general: " + aplicacion;
    }

    /**
     * Proporciona una descripción extendida de la forma de aplicación del medicamento,
     * incluyendo detalles adicionales.
     * 
     * @param detalleExtra detalle adicional para la descripción
     * @return descripción extendida con detalles extra
     */
    public String descripcionAplicacion(String detalleExtra) {
        return descripcionAplicacion() + " (" + detalleExtra + ")";
    }

    /**
     * Método abstracto que obliga a las subclases a implementar la visualización
     * de información específica del medicamento.
     */
    public abstract void mostrarInformacion();

    /**
     * Representación en cadena de todos los atributos del medicamento.
     * 
     * @return cadena con la información completa del medicamento
     */
    @Override
    public String toString() {
        return "Medicamento [peso=" + peso + ", proveedor=" + proveedor + ", aplicacion=" + aplicacion + ", esVencido="
                + esVencido + ", serial=" + serial + ", tamano=" + tamano + ", medida=" + medida + ", estado=" + estado
                + ", formula=" + formula + ", etiqueta=" + etiqueta + ", dosis=" + dosis + ", cliente=" + cliente
                + ", pais=" + pais + ", categoria=" + categoria + ", presentacion=" + Arrays.toString(presentacion)
                + ", anioCreacion=" + anioCreacion + "]";
    }

}

