package co.edu.poli.actividad3.vista;

import co.edu.poli.actividad3.model.*;
import co.edu.poli.actividad3.servicios.ImplementacionOpCrud;
import co.edu.poli.actividad3.servicios.OperacionArchivo;
import co.edu.poli.actividad3.servicios.OperacionCrud;

import java.io.IOException;
import java.util.Scanner;

/**
 * Clase principal Cliente para probar la creación y manejo de medicamentos.
 * 
 * <p>Esta clase realiza pruebas de creación, manejo y visualización de objetos
 * Medicamento y sus subclases, demostrando el uso de polimorfismo y operaciones CRUD.</p>
 * 
 * <p>Incluye las siguientes funcionalidades:</p>
 * <ul>
 *   <li>Creación de instancias de Medicamento, MedicamentoOral y MedicamentoInyectado.</li>
 *   <li>Demostración de métodos sobrescritos y sobrecargados en las clases de medicamentos.</li>
 *   <li>Uso de un arreglo para manejar múltiples objetos Medicamento.</li>
 *   <li>Ejemplo de cálculo de dosis utilizando polimorfismo.</li>
 *   <li>Uso de la implementación ImplementacionOpCrud para realizar operaciones CRUD.</li>
 * </ul>
 * 
 * @author Fabian
 */
public class Cliente {

    public static void main(String[] args) {

        // --- Tu código original de creación y pruebas ---
        Pais pais = new Pais("CO", "Colombia");
        Categoria categoria = new Categoria("ENF001", "18+", "No embarazadas");
        Presentacion pres = new Presentacion("S001", "Vidrio", "Caja", "2026-12", "Jarabe", "250ml", "LabXYZ", "Mantener en frío");
        Proveedor proveedor = new Proveedor("Bogotá", "MedicamentoX", "Medellín", "P123", pais);

        Medicamento medicamento = new MedicamentoOral(0.5, proveedor, "Oral", false, "M001", "Pequeño",
                                              10.5, "Activo", null, "Etiqueta1", 2,
                                              "ClienteX", pais, categoria,
                                              new Presentacion[]{pres}, 2022,
                                              false, "Blíster");

        MedicamentoInyectado medicamentoInyectado = new MedicamentoInyectado(0.7, proveedor, "Inyectado", false, "M003", "Grande",
                                                                             15.0, "Refrigerado", null, "EtiquetaInyectado", 3,
                                                                             "ClienteZ", pais, categoria,
                                                                             new Presentacion[]{pres}, 2021,
                                                                             "Intramuscular", "Desechable");

        MedicamentoOral medicamentoOral = new MedicamentoOral(0.6, proveedor, "Oral", false, "M004", "Mediano",
                                                              12.0, "Activo", null, "EtiquetaOral", 1,
                                                              "ClienteY", pais, categoria,
                                                              new Presentacion[]{pres}, 2023,
                                                              true, "Blíster");

        // Mostrar información de los medicamentos
        System.out.println(medicamento);
        System.out.println("Edad del medicamento: " + medicamento.getEdadActual() + " años");
        System.out.println("\nMEDICAMENTO ESCRITURA");
        System.out.println("Descripción de aplicación (Medicamento): " + medicamento.descripcionAplicacion());

        System.out.println("\nMEDICAMENTO INYECTADO");
        System.out.println(medicamentoInyectado);
        System.out.println("Edad del medicamento inyectado: " + medicamentoInyectado.getEdadActual() + " años");

        System.out.println("\nESCRITURA");
        System.out.println("Descripción de aplicación (Medicamento): " + medicamento.descripcionAplicacion());

        System.out.println("\nSOBRECARGA");
        System.out.println("Descripción de aplicación con detalle (Medicamento): " + medicamento.descripcionAplicacion("Uso Pediatrico"));

        double pesoPaciente = 70.0;

        System.out.println("\n--- Cálculo de dosis ---");
        System.out.println("Dosis de medicamento (oral): " + medicamento.obtenerDosis(pesoPaciente) + " mg");                                                           
        System.out.println("Dosis de medicamento inyectado (double): " + medicamentoInyectado.obtenerDosis(pesoPaciente));
        System.out.println("Dosis de medicamento inyectado (con unidad): " + medicamentoInyectado.obtenerDosisConUnidad(pesoPaciente));
        System.out.println("Dosis de medicamento oral (polimorfismo): " + medicamentoOral.obtenerDosis(pesoPaciente));

        Medicamento[] medicamentos = new Medicamento[5];
        medicamentos[0] = medicamento;
        medicamentos[1] = medicamentoInyectado;
        medicamentos[2] = medicamentoOral;
        medicamentos[3] = null;
        medicamentos[4] = null;

        System.out.println("\n--- Arreglo de medicamentos y sobrescritura ---");
        for (int i = 0; i < medicamentos.length; i++) {
            if (medicamentos[i] != null) {
                System.out.println("Medicamento[" + i + "] (" +
                                   medicamentos[i].getClass().getSimpleName() + ") -> " +
                                   medicamentos[i].obtenerDosis(pesoPaciente));
            } else {
                System.out.println("Medicamento[" + i + "] -> null");
            }
        }

        System.out.println("\nInvocación metodos de Poliformismo");
        System.out.println("Medicamento descripcionAplicacion con parámetro:");
        System.out.println(medicamento.descripcionAplicacion("Uso General"));
        System.out.println(medicamentoInyectado.descripcionAplicacion("Uso Intramuscular"));
        System.out.println(medicamentoOral.descripcionAplicacion("Uso Pediátrico"));

        System.out.println("\nObteniendo el país de origen de los medicamentos:");
        System.out.println("Medicamento Pais: " + medicamento.getPais().getNombre());
        System.out.println("Medicamento Inyectado Pais: " + medicamentoInyectado.getPais().getNombre());
        System.out.println("Medicamento Oral Pais: " + medicamentoOral.getPais().getNombre());

        // -------------- Ahora inicia el menú CRUD --------------
        Scanner scanner = new Scanner(System.in);
        OperacionCrud crud = new ImplementacionOpCrud();

        // Opcional: precargar tus medicamentos creados
        crud.create(medicamento);
        crud.create(medicamentoInyectado);
        crud.create(medicamentoOral);

        // ... (todo tu código anterior)

boolean salir = false;
while (!salir) {
    System.out.println("\n--- Menú CRUD de Medicamentos ---");
    System.out.println("1. Crear medicamento");
    System.out.println("2. Buscar medicamento (Read)");
    System.out.println("3. Actualizar medicamento");
    System.out.println("4. Eliminar medicamento");
    System.out.println("5. Listar medicamentos");
    System.out.println("6. Salir");
    System.out.println("7. Serializar Medicamento");
    System.out.println("8. Deserealizar Medicamento");
    System.out.print("Seleccione una opción: ");

    int opcion;
    try {
        opcion = Integer.parseInt(scanner.nextLine());
    } catch (NumberFormatException e) {
        System.out.println("Por favor ingrese un número válido.");
        continue;
    }

    switch (opcion) {
        case 1:
            crearMedicamentoLimitado(crud, scanner);
            break;
        case 2:
            System.out.print("Ingrese serial del medicamento a buscar: ");
            String serialBuscar = scanner.nextLine();
            Medicamento buscado = crud.read(serialBuscar);
            if (buscado != null) {
                System.out.println("Medicamento encontrado: " + buscado);
            } else {
                System.out.println("Medicamento no encontrado.");
            }
            break;
        case 3:
            actualizarMedicamento(crud, scanner);
            break;
        case 4:
            System.out.print("Ingrese serial del medicamento a eliminar: ");
            String serialEliminar = scanner.nextLine();
            boolean eliminado = crud.delete(serialEliminar);
            System.out.println(eliminado ? "Medicamento eliminado con éxito." : "No se encontró el medicamento.");
            break;
        case 5:
            System.out.println("\nLista de medicamentos:");
            crud.listar();
            break;
        case 6:
            salir = true;
            System.out.println("Saliendo del programa...");
            break;
        case 7: 
            try {
                OperacionArchivo.guardarArchivo(
                    ImplementacionOpCrud.getMedicamentos(),
                    "medicamentos.dat"
                );
                System.out.println("Medicamentos serializados exitosamente.");
            } catch (IOException e) {
                System.out.println("Error al guardar archivo: " + e.getMessage());
            }
            break;
        case 8:  // Cargar desde archivo
            try {
                Medicamento[] cargados = OperacionArchivo.cargarArchivo("medicamentos.dat");
                if (cargados != null) {
                    ImplementacionOpCrud.setMedicamentos(cargados);
                    System.out.println("Medicamentos deserealizados y cargados8 correctamente.");
                } else {
                    System.out.println("No se pudieron cargar medicamentos del archivo.");
                }
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error al cargar archivo: " + e.getMessage());
            }
            break;
        default:
            System.out.println("Opción no válida, intente de nuevo.");
    }
}

scanner.close();

    }

    /**
     * Método para crear un medicamento pidiendo solo 5 datos primitivos como máximo.
     * Los demás campos se establecen con valores por defecto.
     */
    private static void crearMedicamentoLimitado(OperacionCrud crud, Scanner scanner) {
        try {
            System.out.print("Ingrese peso (double): ");
            double peso = Double.parseDouble(scanner.nextLine());

            System.out.print("¿Está vencido? (true/false): ");
            boolean esVencido = Boolean.parseBoolean(scanner.nextLine());

            System.out.print("Ingrese serial (String): ");
            String serial = scanner.nextLine();

            System.out.print("Ingrese medida (double): ");
            double medida = Double.parseDouble(scanner.nextLine());

            System.out.print("Ingrese año de creación (int): ");
            int anioCreacion = Integer.parseInt(scanner.nextLine());

            // Crear el medicamento con valores por defecto para los otros atributos
            Pais paisDefault = new Pais("XX", "Desconocido");
            Categoria categoriaDefault = new Categoria("CAT00", "N/A", "N/A");
            Presentacion[] presentacionDefault = new Presentacion[0];
            Proveedor proveedorDefault = new Proveedor("Ciudad", "Nombre", "Ciudad", "P000", paisDefault);

            Medicamento nuevoMedicamento = new MedicamentoOral(
                peso,
                proveedorDefault,
                "Oral",
                esVencido,
                serial,
                "Mediano",
                medida,
                "Activo",
                null,
                "Etiqueta Default",
                1,
                "Cliente Default",
                paisDefault,
                categoriaDefault,
                presentacionDefault,
                anioCreacion,
                true,
                "Blíster"
            );

            crud.create(nuevoMedicamento);
            System.out.println("Medicamento creado exitosamente.");
        } catch (NumberFormatException e) {
            System.out.println("Error en el formato de entrada, intente de nuevo.");
        }
    }

    /**
     * Método para actualizar un medicamento, permite cambiar algunos datos.
     * Para simplicidad, permite modificar solo el estado y etiqueta.
     */
    private static void actualizarMedicamento(OperacionCrud crud, Scanner scanner) {
        System.out.print("Ingrese serial del medicamento a actualizar: ");
        String serial = scanner.nextLine();

        Medicamento existente = crud.read(serial);
        if (existente == null) {
            System.out.println("Medicamento no encontrado.");
            return;
        }

        System.out.print("Ingrese nuevo estado: ");
        String nuevoEstado = scanner.nextLine();

        System.out.print("Ingrese nueva etiqueta: ");
        String nuevaEtiqueta = scanner.nextLine();

        Medicamento actualizado = new MedicamentoOral(
            existente.getPeso(),
            existente.getProveedor(),
            existente.getAplicacion(),
            existente.isEsVencido(),
            existente.getSerial(),
            existente.getTamano(),
            existente.getMedida(),
            nuevoEstado,
            existente.getFormula(),
            nuevaEtiqueta,
            existente.getDosis(),
            existente.getCliente(),
            existente.getPais(),
            existente.getCategoria(),
            existente.getPresentacion(),
            existente.getAnioCreacion(),
            true,
            "Blíster"
        );

        crud.update(serial, actualizado);
        System.out.println("Medicamento actualizado correctamente.");
    }
}


