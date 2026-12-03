<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="java.util.List, com.uniko.modelo.Cliente, com.uniko.modelo.Pedido" %>
<%!
    /** Escapa caracteres especiales de HTML para evitar inyección de código. */
    private static String esc(Object valor) {
        if (valor == null) {
            return "";
        }
        return valor.toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>
<c:set var="titulo" value="Pedido" scope="request"/>
<%@ include file="encabezado.jspf" %>
<%
    // Datos enviados por PedidoServlet
    Pedido pedido = (Pedido) request.getAttribute("pedido");
    @SuppressWarnings("unchecked")
    List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
    String error = (String) request.getAttribute("error");
    String contexto = request.getContextPath();

    boolean esNuevo = pedido.getIdPedido() == 0;
    int idClienteActual = (pedido.getCliente() == null) ? 0 : pedido.getCliente().getIdCliente();
    String estadoActual = (pedido.getEstado() == null) ? "PENDIENTE" : pedido.getEstado();
%>

<h2><%= esNuevo ? "Nuevo pedido" : "Editar pedido" %></h2>

<% if (error != null) { %>
    <p><strong><%= esc(error) %></strong></p>
<% } %>

<form action="<%= contexto %>/pedidos" method="post">
    <input type="hidden" name="idPedido" value="<%= esNuevo ? "" : String.valueOf(pedido.getIdPedido()) %>">

    <p>
        <label for="idCliente">Cliente</label><br>
        <select id="idCliente" name="idCliente" required>
            <option value="">Seleccione un cliente</option>
            <% if (clientes != null) {
                   for (Cliente c : clientes) { %>
            <option value="<%= c.getIdCliente() %>"
                    <%= (c.getIdCliente() == idClienteActual) ? "selected" : "" %>>
                <%= esc(c.getNombre()) %> <%= esc(c.getApellido()) %>
            </option>
            <%     }
               } %>
        </select>
    </p>

    <p>
        <label for="descripcion">Descripción</label><br>
        <input type="text" id="descripcion" name="descripcion" maxlength="255" required
               value="<%= esc(pedido.getDescripcion()) %>">
    </p>

    <p>
        <label for="fechaPedido">Fecha del pedido</label><br>
        <input type="date" id="fechaPedido" name="fechaPedido" required
               value="<%= esc(pedido.getFechaPedido()) %>">
    </p>

    <p>
        <label for="fechaEntrega">Fecha de entrega</label><br>
        <input type="date" id="fechaEntrega" name="fechaEntrega"
               value="<%= esc(pedido.getFechaEntrega()) %>">
    </p>

    <p>
        <label for="estado">Estado</label><br>
        <select id="estado" name="estado" required>
            <option value="PENDIENTE" <%= "PENDIENTE".equals(estadoActual) ? "selected" : "" %>>Pendiente</option>
            <option value="EN_PROCESO" <%= "EN_PROCESO".equals(estadoActual) ? "selected" : "" %>>En proceso</option>
            <option value="ENTREGADO" <%= "ENTREGADO".equals(estadoActual) ? "selected" : "" %>>Entregado</option>
        </select>
    </p>

    <p>
        <label for="precio">Precio</label><br>
        <input type="number" id="precio" name="precio" min="0" step="0.01" required
               value="<%= pedido.getPrecio() > 0 ? String.valueOf(pedido.getPrecio()) : "" %>">
    </p>

    <p>
        <button type="submit">Guardar</button>
        <a href="<%= contexto %>/pedidos">Cancelar</a>
    </p>
</form>

<%@ include file="pie.jspf" %>