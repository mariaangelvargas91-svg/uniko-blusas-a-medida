<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" import="java.time.LocalTime" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%!
    // Declaración JSP: método disponible en toda la página
    private String saludar(int hora) {
        if (hora < 12) {
            return "Buenos días";
        } else if (hora < 18) {
            return "Buenas tardes";
        }
        return "Buenas noches";
    }
%>
<%
    // Scriptlet: lógica Java dentro de la página
    String saludo = saludar(LocalTime.now().getHour());

    // Objeto implícito session: contador de visitas por sesión
    Integer visitas = (Integer) session.getAttribute("visitas");
    visitas = (visitas == null) ? 1 : visitas + 1;
    session.setAttribute("visitas", visitas);
%>
<c:set var="titulo" value="Inicio"/>
<%@ include file="/WEB-INF/jsp/encabezado.jspf" %>

<section class="tarjeta">
    <h1><%= saludo %>, bienvenida a Uniko</h1>
    <p>Sistema de gestión de clientes y medidas para blusas a medida.</p>
    <p>Visitas en esta sesión: <strong>${visitas}</strong></p>
    <p>
        <a class="boton" href="${pageContext.request.contextPath}/clientes">Ver clientes</a>
        <a class="boton secundario" href="${pageContext.request.contextPath}/clientes?accion=nuevo">Registrar cliente</a>
    </p>
</section>

<%@ include file="/WEB-INF/jsp/pie.jspf" %>
