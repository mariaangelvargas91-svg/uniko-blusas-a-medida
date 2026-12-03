package com.uniko.controlador;

import com.uniko.dao.ClienteDAO;
import com.uniko.dao.PedidoDAO;
import com.uniko.modelo.Cliente;
import com.uniko.modelo.Pedido;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Controlador del módulo de pedidos.
 * GET  -> consultas y formularios (listar, nuevo, editar).
 * POST -> operaciones que modifican datos (guardar, eliminar).
 */
@WebServlet(name = "PedidoServlet", urlPatterns = {"/pedidos"})
public class PedidoServlet extends HttpServlet {

    private static final String VISTA_LISTADO = "/WEB-INF/jsp/pedidos-listado.jsp";
    private static final String VISTA_FORMULARIO = "/WEB-INF/jsp/pedidos-formulario.jsp";
    private static final String ESTADO_INICIAL = "PENDIENTE";
    private static final String MENSAJE_DATOS_INVALIDOS =
            "Revise los datos: cliente, descripción, fecha del pedido, estado "
                    + "y precio son obligatorios y deben tener un formato válido.";

    private final PedidoDAO pedidoDAO = new PedidoDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();

    /** Atiende las consultas: listar (por defecto), nuevo y editar. */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo":
                Pedido nuevo = new Pedido();
                nuevo.setFechaPedido(LocalDate.now());
                nuevo.setEstado(ESTADO_INICIAL);
                mostrarFormulario(request, response, nuevo);
                break;
            case "editar":
                editarPedido(request, response);
                break;
            default:
                listarPedidos(request, response);
        }
    }

    /** Atiende las operaciones que modifican datos: guardar y eliminar. */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        if ("eliminar".equals(accion)) {
            eliminarPedido(request, response);
        } else {
            guardarPedido(request, response);
        }
    }

    /** Muestra el listado de todos los pedidos. */
    private void listarPedidos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("pedidos", pedidoDAO.consultarPedidos());
        request.getRequestDispatcher(VISTA_LISTADO).forward(request, response);
    }

    /** Carga un pedido existente en el formulario para editarlo. */
    private void editarPedido(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Pedido pedido = null;
        try {
            pedido = pedidoDAO.consultarPedidoPorId(
                    Integer.parseInt(leer(request, "id")));
        } catch (NumberFormatException e) {
            System.out.println("Identificador de pedido inválido: " + e.getMessage());
        }

        if (pedido == null) {
            request.setAttribute("error", "El pedido solicitado no existe.");
            listarPedidos(request, response);
        } else {
            mostrarFormulario(request, response, pedido);
        }
    }

    /** Valida los datos del formulario y registra o actualiza el pedido. */
    private void guardarPedido(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Pedido pedido = new Pedido();
        boolean esNuevo = leer(request, "idPedido").isEmpty();

        try {
            if (!esNuevo) {
                pedido.setIdPedido(Integer.parseInt(leer(request, "idPedido")));
            }
            Cliente cliente = clienteDAO.consultarClientePorId(
                    Integer.parseInt(leer(request, "idCliente")));
            if (cliente == null || leer(request, "descripcion").isEmpty()
                    || leer(request, "estado").isEmpty()) {
                throw new IllegalArgumentException(MENSAJE_DATOS_INVALIDOS);
            }

            pedido.setCliente(cliente);
            pedido.setDescripcion(leer(request, "descripcion"));
            pedido.setFechaPedido(LocalDate.parse(leer(request, "fechaPedido")));
            if (!leer(request, "fechaEntrega").isEmpty()) {
                pedido.setFechaEntrega(LocalDate.parse(leer(request, "fechaEntrega")));
            }
            pedido.setEstado(leer(request, "estado"));
            pedido.setPrecio(Double.parseDouble(leer(request, "precio")));
        } catch (IllegalArgumentException | DateTimeParseException e) {
            request.setAttribute("error", MENSAJE_DATOS_INVALIDOS);
            mostrarFormulario(request, response, pedido);
            return;
        }

        boolean guardado = esNuevo
                ? pedidoDAO.insertarPedido(pedido)
                : pedidoDAO.actualizarPedido(pedido);

        if (guardado) {
            response.sendRedirect(request.getContextPath() + "/pedidos");
        } else {
            request.setAttribute("error", "No fue posible guardar el pedido.");
            mostrarFormulario(request, response, pedido);
        }
    }

    /** Elimina el pedido indicado y regresa al listado. */
    private void eliminarPedido(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            pedidoDAO.eliminarPedido(Integer.parseInt(leer(request, "id")));
        } catch (NumberFormatException e) {
            System.out.println("Identificador de pedido inválido: " + e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/pedidos");
    }

    /** Envía a la vista el pedido y la lista de clientes para el formulario. */
    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response,
                                   Pedido pedido) throws ServletException, IOException {
        request.setAttribute("pedido", pedido);
        request.setAttribute("clientes", clienteDAO.consultarClientes());
        request.getRequestDispatcher(VISTA_FORMULARIO).forward(request, response);
    }

    /** Lee un parámetro de la petición sin espacios; retorna "" si no llegó. */
    private String leer(HttpServletRequest request, String nombre) {
        String valor = request.getParameter(nombre);
        return valor == null ? "" : valor.trim();
    }
}