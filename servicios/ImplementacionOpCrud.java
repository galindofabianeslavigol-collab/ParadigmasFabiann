package co.edu.poli.actividad3.servicios; // ← ¡Asegúrate de que esto coincida con la ubicación del archivo!

import co.edu.poli.actividad3.model.Medicamento;
import java.util.Arrays;

/**
 * Implementación de la interfaz {@link OperacionCrud} que maneja operaciones CRUD
 * sobre objetos {@link Medicamento} utilizando un arreglo dinámico en lugar de Listas.
 * 
 * <p>Esta clase permite agregar, buscar, actualizar, eliminar y listar medicamentos.
 * Cuando el arreglo se llena, se expande automáticamente para permitir más inserciones.</p>
 * 
 * <p><strong>Importante:</strong> El almacenamiento se realiza en memoria (no persistente)
 * y no es seguro para múltiples hilos (no es thread-safe).</p>
 * 
 * @author Fabian Galindo Rojas
 */
public class ImplementacionOpCrud implements OperacionCrud {

    /** Arreglo que almacena los medicamentos registrados */
    private static Medicamento[] medicamentos = new Medicamento[5]; // Tamaño inicial
        public static Medicamento[] getMedicamentos() {
        return medicamentos;
    }

    public static void setMedicamentos(Medicamento[] medicamentos) {
        ImplementacionOpCrud.medicamentos = medicamentos;
    }


    /**
     * Crea un nuevo medicamento si el serial no está repetido.
     * 
     * @param medicamento El medicamento a registrar
     * @return El medicamento creado, o {@code null} si ya existe uno con el mismo serial
     */
    @Override
    public Medicamento create(Medicamento medicamento) {
        if (read(medicamento.getSerial()) != null) {
            System.out.println("Ya existe un medicamento con ese serial.");
            return null;
        }

        boolean insertado = false;

        for (int i = 0; i < medicamentos.length; i++) {
            if (medicamentos[i] == null) {
                medicamentos[i] = medicamento;
                insertado = true;
                break;
            }
        }

        if (!insertado) {
            medicamentos = Arrays.copyOf(medicamentos, medicamentos.length + 5);
            medicamentos[medicamentos.length - 5] = medicamento;
        }

        System.out.println("Medicamento agregado: " + medicamento.getSerial());
        return medicamento;
    }

    /**
     * Busca un medicamento por su serial.
     * 
     * @param serial El serial único del medicamento
     * @return El medicamento encontrado, o {@code null} si no existe
     */
    @Override
    public Medicamento read(String serial) {
        for (Medicamento m : medicamentos) {
            if (m != null && m.getSerial().equalsIgnoreCase(serial)) {
                return m;
            }
        }
        return null;
    }

    /**
     * Actualiza un medicamento existente con un nuevo objeto.
     * 
     * @param serial El serial del medicamento a actualizar
     * @param nuevoMedicamento El nuevo objeto con los datos actualizados
     * @return El medicamento actualizado, o {@code null} si no se encontró
     */
    @Override
    public Medicamento update(String serial, Medicamento nuevoMedicamento) {
        for (int i = 0; i < medicamentos.length; i++) {
            if (medicamentos[i] != null && medicamentos[i].getSerial().equalsIgnoreCase(serial)) {
                medicamentos[i] = nuevoMedicamento;
                System.out.println("Medicamento actualizado: " + serial);
                return nuevoMedicamento;
            }
        }
        System.out.println("Medicamento no encontrado para actualizar: " + serial);
        return null;
    }

    /**
     * Elimina un medicamento del arreglo según su serial.
     * 
     * @param serial El serial del medicamento a eliminar
     * @return {@code true} si se eliminó correctamente, {@code false} si no se encontró
     */
    @Override
    public boolean delete(String serial) {
        for (int i = 0; i < medicamentos.length; i++) {
            if (medicamentos[i] != null && medicamentos[i].getSerial().equalsIgnoreCase(serial)) {
                medicamentos[i] = null;
                System.out.println("Medicamento eliminado: " + serial);
                return true;
            }
        }
        System.out.println("Medicamento no encontrado para eliminar: " + serial);
        return false;
    }

    /**
     * Muestra en consola la lista completa de medicamentos registrados.
     * Si el arreglo está vacío, informa que no hay registros.
     */
    @Override
    public void listar() {
        System.out.println("\nListado de medicamentos:");
        boolean vacio = true;
        for (Medicamento m : medicamentos) {
            if (m != null) {
                System.out.println(m);
                vacio = false;
            }
        }
        if (vacio) {
            System.out.println("No hay medicamentos registrados.");

    }
}
}

