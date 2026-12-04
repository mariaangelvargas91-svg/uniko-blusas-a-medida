<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="java.util.List, com.uniko.modelo.Pedido" %>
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
<c:set var="titulo" value="Pedidos" scope="request"/>
<%@ include file="encabezado.jspf" %>
<%
    // Datos enviados por PedidoServlet
    @SuppressWarnings("unchecked")
    List<Pedido> pedidos = (List<Pedido>) request.getAttribute("pedidos");
    String error = (String) request.getAttribute("error");
    String contexto = request.getContextPath();
%>

<h2>Pedidos</h2>

<% if (error != null) { %>
    <p><strong><%= esc(error) %></strong></p>
<% } %>

<%-- Mensajes de resultado enviados por PedidoServlet --%>
<%
    String resultado = request.getParameter("msg");
    if ("registrado".equals(resultado)) { %>
    <p><strong>Pedido registrado correctamente.</strong></p>
<% } else if ("actualizado".equals(resultado)) { %>
    <p><strong>Pedido actualizado correctamente.</strong></p>
<% } else if ("eliminado".equals(resultado)) { %>
    <p><strong>Pedido eliminado correctamente.</strong></p>
<% } else if ("error".equals(resultado)) { %>
    <p><strong>No se pudo completar la operación.</strong></p>
<% } %>

<p><a href="<%= contexto %>/pedidos?accion=nuevo">Nuevo pedido</a></p>

<table border="1" cellpadding="6" cellspacing="0">
    <thead>
        <tr>
            <th>N.º</th>
            <th>Cliente</th>
            <th>Descripción</th>
            <th>Fecha pedido</th>
            <th>Entrega</th>
            <th>Estado</th>
            <th>Precio</th>
            <th>Acciones</th>
        </tr>
    </thead>
    <tbody>
    <% if (pedidos == null || pedidos.isEmpty()) { %>
        <tr><td colspan="8">No hay pedidos registrados.</td></tr>
    <% } else {
           for (Pedido p : pedidos) { %>
        <tr>
            <td><%= p.getIdPedido() %></td>
            <td><%= esc(p.getCliente().getNombre()) %> <%= esc(p.getCliente().getApellido()) %></td>
            <td><%= esc(p.getDescripcion()) %></td>
            <td><%= esc(p.getFechaPedido()) %></td>
            <td><%= esc(p.getFechaEntrega()) %></td>
            <td><%= esc(p.getEstado()) %></td>
            <td><%= p.getPrecio() %></td>
            <td>
                <a href="<%= contexto %>/pedidos?accion=editar&id=<%= p.getIdPedido() %>">Editar</a>
                <form action="<%= contexto %>/pedidos" method="post" style="display:inline;"
                      onsubmit="return confirm('¿Eliminar este pedido?');">
                    <input type="hidden" name="accion" value="eliminar">
                    <input type="hidden" name="id" value="<%= p.getIdPedido() %>">
                    <button type="submit">Eliminar</button>
                </form>
            </td>
        </tr>
    <%     }
       } %>
    </tbody>
</table>

<%@ include file="pie.jspf" %>