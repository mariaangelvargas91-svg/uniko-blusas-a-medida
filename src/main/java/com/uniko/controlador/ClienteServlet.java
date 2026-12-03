package com.uniko.controlador;

import com.uniko.dao.ClienteDAO;
import com.uniko.modelo.Cliente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Controlador del módulo de clientes.
 * GET  -> consultas y formularios (listar, buscar, nuevo, editar).
 * POST -> operaciones que modifican datos (guardar, eliminar).
 */
@WebServlet(name = "ClienteServlet", urlPatterns = {"/clientes"})
public class ClienteServlet extends HttpServlet {

    private static final String VISTA_LISTADO = "/WEB-INF/jsp/listado.jsp";
    private static final String VISTA_FORMULARIO = "/WEB-INF/jsp/formulario.jsp";

    private final ClienteDAO clienteDAO = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo" -> mostrarFormulario(request, response, new Cliente());
            case "editar" -> prepararEdicion(request, response);
            default -> listarClientes(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        if ("guardar".equals(accion)) {
            guardarCliente(request, response);
        } else if ("eliminar".equals(accion)) {
            eliminarCliente(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/clientes");
        }
    }

    private void listarClientes(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String busqueda = request.getParameter("q");
        List<Cliente> listaClientes;
        if (busqueda == null || busqueda.isBlank()) {
            listaClientes = clienteDAO.consultarClientes();
        } else {
            listaClientes = clienteDAO.buscarClientes(busqueda.trim());
        }
        request.setAttribute("clientes", listaClientes);
        request.getRequestDispatcher(VISTA_LISTADO).forward(request, response);
    }

    private void prepararEdicion(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int idCliente = leerEntero(request.getParameter("id"));
        Cliente cliente = clienteDAO.consultarClientePorId(idCliente);
        if (cliente == null) {
            response.sendRedirect(request.getContextPath() + "/clientes?msg=noexiste");
            return;
        }
        mostrarFormulario(request, response, cliente);
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response,
                                   Cliente cliente) throws ServletException, IOException {
        request.setAttribute("cliente", cliente);
        request.getRequestDispatcher(VISTA_FORMULARIO).forward(request, response);
    }

    private void guardarCliente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Cliente cliente = new Cliente();
        String error;
        int idCliente = leerEntero(request.getParameter("idCliente"));
        cliente.setIdCliente(idCliente);

        try {
            cliente.setNombre(leerTexto(request.getParameter("nombre")));
            cliente.setApellido(leerTexto(request.getParameter("apellido")));
            cliente.setTelefono(leerTexto(request.getParameter("telefono")));
            cliente.setCorreo(leerTexto(request.getParameter("correo")));
            cliente.setBusto(leerDecimal(request.getParameter("busto")));
            cliente.setCintura(leerDecimal(request.getParameter("cintura")));
            cliente.setCadera(leerDecimal(request.getParameter("cadera")));
            cliente.setLargoBlusa(leerDecimal(request.getParameter("largoBlusa")));
            cliente.setAnchoHombro(leerDecimal(request.getParameter("anchoHombro")));
            cliente.setLargoManga(leerDecimal(request.getParameter("largoManga")));
            error = validarCliente(cliente);
        } catch (NumberFormatException e) {
            error = "Todas las medidas son obligatorias y deben ser números válidos.";
        }

        if (error != null) {
            request.setAttribute("error", error);
            mostrarFormulario(request, response, cliente);
            return;
        }

        boolean exito;
        String mensaje;
        if (idCliente > 0) {
            exito = clienteDAO.actualizarCliente(cliente);
            mensaje = exito ? "actualizado" : "error";
        } else {
            exito = clienteDAO.insertarCliente(cliente);
            mensaje = exito ? "registrado" : "error";
        }
        response.sendRedirect(request.getContextPath() + "/clientes?msg=" + mensaje);
    }

    private void eliminarCliente(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int idCliente = leerEntero(request.getParameter("id"));
        boolean exito = clienteDAO.eliminarCliente(idCliente);
        response.sendRedirect(request.getContextPath() + "/clientes?msg=" + (exito ? "eliminado" : "error"));
    }

    /** Valida las reglas de negocio; retorna el mensaje de error o null si todo es correcto. */
    private String validarCliente(Cliente cliente) {
        if (cliente.getNombre().isEmpty() || cliente.getApellido().isEmpty()) {
            return "El nombre y el apellido son obligatorios.";
        }
        if (!cliente.getTelefono().isEmpty() && !cliente.getTelefono().matches("\\d{7,15}")) {
            return "El teléfono debe tener entre 7 y 15 dígitos.";
        }
        if (!cliente.getCorreo().isEmpty() && !cliente.getCorreo().contains("@")) {
            return "El correo electrónico no es válido.";
        }
        double[] medidas = {cliente.getBusto(), cliente.getCintura(), cliente.getCadera(),
                cliente.getLargoBlusa(), cliente.getAnchoHombro(), cliente.getLargoManga()};
        for (double medida : medidas) {
            if (medida <= 0 || medida > 200) {
                return "Las medidas deben estar entre 1 y 200 cm.";
            }
        }
        return null;
    }

    private String leerTexto(String valor) {
        return valor == null ? "" : valor.trim();
    }

    private int leerEntero(String valor) {
        try {
            return valor == null ? 0 : Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private double leerDecimal(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new NumberFormatException("Valor vacío");
        }
        return Double.parseDouble(valor.trim().replace(',', '.'));
    }
}
