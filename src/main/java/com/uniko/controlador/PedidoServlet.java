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
import java.util.List;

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
    private static final List<String> ESTADOS_VALIDOS = List.of("PENDIENTE", "EN_PROCESO", "ENTREGADO");
    private static final int LONGITUD_MAXIMA_DESCRIPCION = 255;
    private static final double PRECIO_MAXIMO = 100_000_000;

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

        if (!esNuevo) {
            try {
                pedido.setIdPedido(Integer.parseInt(leer(request, "idPedido")));
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/pedidos?msg=error");
                return;
            }
        }

        String error = cargarYValidar(request, pedido);
        if (error != null) {
            request.setAttribute("error", error);
            mostrarFormulario(request, response, pedido);
            return;
        }

        boolean guardado = esNuevo
                ? pedidoDAO.insertarPedido(pedido)
                : pedidoDAO.actualizarPedido(pedido);

        if (guardado) {
            String mensaje = esNuevo ? "registrado" : "actualizado";
            response.sendRedirect(request.getContextPath() + "/pedidos?msg=" + mensaje);
        } else {
            request.setAttribute("error", "No fue posible guardar el pedido.");
            mostrarFormulario(request, response, pedido);
        }
    }

    /**
     * Copia los datos del formulario al pedido y valida las reglas de negocio.
     * Los datos se copian siempre, para que el formulario conserve lo escrito si hay un error.
     *
     * @return mensaje del primer error encontrado, o null si todo es correcto
     */
    private String cargarYValidar(HttpServletRequest request, Pedido pedido) {
        Cliente cliente = null;
        try {
            cliente = clienteDAO.consultarClientePorId(
                    Integer.parseInt(leer(request, "idCliente")));
        } catch (NumberFormatException e) {
            cliente = null;
        }
        pedido.setCliente(cliente);
        pedido.setDescripcion(leer(request, "descripcion"));
        pedido.setEstado(leer(request, "estado"));

        boolean fechaPedidoValida = true;
        try {
            pedido.setFechaPedido(LocalDate.parse(leer(request, "fechaPedido")));
        } catch (DateTimeParseException e) {
            fechaPedidoValida = false;
        }

        boolean fechaEntregaValida = true;
        if (!leer(request, "fechaEntrega").isEmpty()) {
            try {
                pedido.setFechaEntrega(LocalDate.parse(leer(request, "fechaEntrega")));
            } catch (DateTimeParseException e) {
                fechaEntregaValida = false;
            }
        }

        boolean precioValido = true;
        try {
            double precio = Double.parseDouble(leer(request, "precio").replace(',', '.'));
            if (Double.isNaN(precio) || Double.isInfinite(precio)) {
                precioValido = false;
            } else {
                pedido.setPrecio(precio);
            }
        } catch (NumberFormatException e) {
            precioValido = false;
        }

        if (cliente == null) {
            return "Debe seleccionar un cliente válido.";
        }
        if (pedido.getDescripcion().isEmpty()) {
            return "La descripción es obligatoria.";
        }
        if (pedido.getDescripcion().length() > LONGITUD_MAXIMA_DESCRIPCION) {
            return "La descripción no puede superar los " + LONGITUD_MAXIMA_DESCRIPCION + " caracteres.";
        }
        if (!fechaPedidoValida) {
            return "La fecha del pedido es obligatoria y debe tener un formato válido.";
        }
        if (pedido.getFechaPedido().isAfter(LocalDate.now())) {
            return "La fecha del pedido no puede ser futura.";
        }
        if (!fechaEntregaValida) {
            return "La fecha de entrega no tiene un formato válido.";
        }
        if (pedido.getFechaEntrega() != null
                && pedido.getFechaEntrega().isBefore(pedido.getFechaPedido())) {
            return "La fecha de entrega no puede ser anterior a la fecha del pedido.";
        }
        if (!ESTADOS_VALIDOS.contains(pedido.getEstado())) {
            return "El estado seleccionado no es válido.";
        }
        if (!precioValido || pedido.getPrecio() <= 0 || pedido.getPrecio() > PRECIO_MAXIMO) {
            return "El precio debe ser un número mayor que 0 y no superar 100.000.000.";
        }
        return null;
    }

    /** Elimina el pedido indicado y regresa al listado con un mensaje de resultado. */
    private void eliminarPedido(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        boolean eliminado = false;
        try {
            eliminado = pedidoDAO.eliminarPedido(Integer.parseInt(leer(request, "id")));
        } catch (NumberFormatException e) {
            System.out.println("Identificador de pedido inválido: " + e.getMessage());
        }
        response.sendRedirect(request.getContextPath()
                + "/pedidos?msg=" + (eliminado ? "eliminado" : "error"));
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
