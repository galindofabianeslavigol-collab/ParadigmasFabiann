package co.edu.poli.actividad3.servicios;

import co.edu.poli.actividad3.model.Medicamento;
import co.edu.poli.actividad3.servicios.OperacionArchivo;
import java.io.IOException;
import java.lang.ClassNotFoundException;


import java.io.*;

/**
 * Clase para realizar operaciones de serialización y deserialización
 * de un arreglo de Medicamento a un archivo y desde un archivo.
 * 
 * Usa la serialización estándar de Java para persistencia binaria.
 * 
 * @author Fabian
 */
public class OperacionArchivo {

    /**
     * Guarda un arreglo de medicamentos en un archivo binario.
     * 
     * @param medicamentos arreglo de Medicamento a guardar
     * @param rutaArchivo ruta del archivo donde se guardará la información
     * @throws IOException si hay un error de escritura
     */
    public static void guardarArchivo(Medicamento[] medicamentos, String rutaArchivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            oos.writeObject(medicamentos);
            System.out.println("Medicamentos guardados en archivo: " + rutaArchivo);
        }
    }

    /**
     * Carga un arreglo de medicamentos desde un archivo binario.
     * 
     * @param rutaArchivo ruta del archivo desde donde se cargará la información
     * @return arreglo de Medicamento cargado, o null si no se pudo leer
     * @throws IOException si hay un error de lectura
     * @throws ClassNotFoundException si la clase Medicamento no está disponible
     */
    public static Medicamento[] cargarArchivo(String rutaArchivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaArchivo))) {
            Object obj = ois.readObject();
            if (obj instanceof Medicamento[]) {
                System.out.println("Medicamentos cargados desde archivo: " + rutaArchivo);
                return (Medicamento[]) obj;
            } else {
                System.out.println("El contenido del archivo no es un arreglo de Medicamento.");
                return null;
            }
            
        }
    }
}
