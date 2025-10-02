package co.edu.poli.actividad3.servicios;

import co.edu.poli.actividad3.model.Medicamento;

/**
 * Interfaz que define las operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * para manejar objetos {@link Medicamento}.
 * 
 * <p>Estas operaciones permiten gestionar medicamentos a través de métodos
 * para crear, buscar, modificar, eliminar y listar los registros.</p>
 * 
 * @author TuNombre
 */
public interface OperacionCrud {

    /**
     * Crea un nuevo medicamento.
     * 
     * @param medicamento El medicamento a crear
     * @return El medicamento creado o {@code null} si la creación falla (por ejemplo, serial duplicado)
     */
    Medicamento create(Medicamento medicamento);

    /**
     * Busca un medicamento por su serial.
     * 
     * @param serial El serial único del medicamento a buscar
     * @return El medicamento encontrado o {@code null} si no existe
     */
    Medicamento read(String serial);

    /**
     * Actualiza un medicamento existente identificado por su serial.
     * 
     * @param serial El serial del medicamento a actualizar
     * @param nuevoMedicamento El nuevo medicamento con la información actualizada
     * @return El medicamento actualizado o {@code null} si no se encontró
     */
    Medicamento update(String serial, Medicamento nuevoMedicamento);

    /**
     * Elimina un medicamento identificado por su serial.
     * 
     * @param serial El serial del medicamento a eliminar
     * @return {@code true} si se eliminó exitosamente, {@code false} si no se encontró
     */
    boolean delete(String serial);

    /**
     * Lista todos los medicamentos registrados.
     * Este método imprime la lista por consola.
     */
    void listar();
}
