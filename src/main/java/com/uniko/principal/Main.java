package com.uniko.principal;

import com.uniko.dao.ClienteDAO;
import com.uniko.modelo.Cliente;

import java.util.Scanner;

/**
 * Menú por consola del módulo de gestión de clientes de Uniko.
 */
public class Main {

    public static void main(String[] args) {
        ClienteDAO clienteDAO = new ClienteDAO();
        Scanner lector = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== UNIKO - Blusas a medida ===");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Consultar clientes");
            System.out.println("3. Actualizar cliente");
            System.out.println("4. Eliminar cliente");
            System.out.println("0. Salir");
            opcion = (int) leerNumero(lector, "Opción: ");

            switch (opcion) {
                case 1 -> {
                    Cliente cliente = leerDatosCliente(lector);
                    System.out.println(clienteDAO.insertarCliente(cliente)
                            ? "Cliente registrado." : "No se pudo registrar.");
                }
                case 2 -> {
                    var lista = clienteDAO.consultarClientes();
                    if (lista.isEmpty()) {
                        System.out.println("No hay clientes registrados.");
                    }
                    for (Cliente c : lista) {
                        System.out.println(c.getIdCliente() + " | " + c.getNombre() + " " + c.getApellido()
                                + " | Tel: " + c.getTelefono()
                                + " | Busto: " + c.getBusto() + " | Cintura: " + c.getCintura()
                                + " | Cadera: " + c.getCadera() + " | Largo: " + c.getLargoBlusa()
                                + " | Hombro: " + c.getAnchoHombro() + " | Manga: " + c.getLargoManga());
                    }
                }
                case 3 -> {
                    int id = (int) leerNumero(lector, "ID del cliente a actualizar: ");
                    if (clienteDAO.consultarClientePorId(id) == null) {
                        System.out.println("No existe un cliente con ese ID.");
                    } else {
                        Cliente cliente = leerDatosCliente(lector);
                        cliente.setIdCliente(id);
                        System.out.println(clienteDAO.actualizarCliente(cliente)
                                ? "Cliente actualizado." : "No se pudo actualizar.");
                    }
                }
                case 4 -> {
                    int id = (int) leerNumero(lector, "ID del cliente a eliminar: ");
                    System.out.println(clienteDAO.eliminarCliente(id)
                            ? "Cliente eliminado." : "No se pudo eliminar (verifique el ID).");
                }
                case 0 -> System.out.println("Hasta pronto.");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private static Cliente leerDatosCliente(Scanner lector) {
        System.out.print("Nombre: ");
        String nombre = lector.nextLine();
        System.out.print("Apellido: ");
        String apellido = lector.nextLine();
        System.out.print("Teléfono: ");
        String telefono = lector.nextLine();
        System.out.print("Correo: ");
        String correo = lector.nextLine();
        double busto = leerNumero(lector, "Busto (cm): ");
        double cintura = leerNumero(lector, "Cintura (cm): ");
        double cadera = leerNumero(lector, "Cadera (cm): ");
        double largoBlusa = leerNumero(lector, "Largo de blusa (cm): ");
        double anchoHombro = leerNumero(lector, "Ancho de hombro (cm): ");
        double largoManga = leerNumero(lector, "Largo de manga (cm): ");
        return new Cliente(nombre, apellido, telefono, correo, busto, cintura, cadera,
                largoBlusa, anchoHombro, largoManga);
    }

    /** Lee un número validando la entrada; repite hasta que sea válido. */
    private static double leerNumero(Scanner lector, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(lector.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido, ingrese un número.");
            }
        }
    }
}
