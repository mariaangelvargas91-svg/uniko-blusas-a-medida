<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Listado de clientes"/>
<%@ include file="/WEB-INF/jsp/encabezado.jspf" %>

<h1>Clientes registrados</h1>

<%-- Mensajes de resultado enviados por el servlet --%>
<c:if test="${not empty param.msg}">
    <c:choose>
        <c:when test="${param.msg == 'registrado'}"><div class="mensaje ok">Cliente registrado correctamente.</div></c:when>
        <c:when test="${param.msg == 'actualizado'}"><div class="mensaje ok">Cliente actualizado correctamente.</div></c:when>
        <c:when test="${param.msg == 'eliminado'}"><div class="mensaje ok">Cliente eliminado correctamente.</div></c:when>
        <c:when test="${param.msg == 'noexiste'}"><div class="mensaje error">El cliente solicitado no existe.</div></c:when>
        <c:otherwise><div class="mensaje error">No se pudo completar la operación.</div></c:otherwise>
    </c:choose>
</c:if>

<%-- Formulario de búsqueda con método GET --%>
<form action="${pageContext.request.contextPath}/clientes" method="get" class="busqueda">
    <input type="text" name="q" placeholder="Buscar por nombre o apellido"
           value="<c:out value='${param.q}'/>">
    <button type="submit" class="boton">Buscar</button>
    <a class="boton secundario" href="${pageContext.request.contextPath}/clientes">Limpiar</a>
</form>

<div class="tabla-scroll">
<table>
    <thead>
        <tr>
            <th>ID</th><th>Cliente</th><th>Teléfono</th><th>Correo</th>
            <th>Busto</th><th>Cintura</th><th>Cadera</th>
            <th>Largo</th><th>Hombro</th><th>Manga</th><th>Acciones</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="cli" items="${clientes}">
            <tr>
                <td><c:out value="${cli.idCliente}"/></td>
                <td><c:out value="${cli.nombre} ${cli.apellido}"/></td>
                <td><c:out value="${cli.telefono}"/></td>
                <td><c:out value="${cli.correo}"/></td>
                <td>${cli.busto}</td>
                <td>${cli.cintura}</td>
                <td>${cli.cadera}</td>
                <td>${cli.largoBlusa}</td>
                <td>${cli.anchoHombro}</td>
                <td>${cli.largoManga}</td>
                <td class="acciones">
                    <%-- Editar: enlace GET --%>
                    <a class="boton pequeno" href="${pageContext.request.contextPath}/clientes?accion=editar&id=${cli.idCliente}">Editar</a>
                    <%-- Eliminar: formulario POST con confirmación --%>
                    <form action="${pageContext.request.contextPath}/clientes" method="post"
                          onsubmit="return confirm('¿Eliminar a este cliente?');">
                        <input type="hidden" name="accion" value="eliminar">
                        <input type="hidden" name="id" value="${cli.idCliente}">
                        <button type="submit" class="boton pequeno peligro">Eliminar</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty clientes}">
            <tr><td colspan="11" class="vacio">No hay clientes para mostrar.</td></tr>
        </c:if>
    </tbody>
</table>
</div>

<p><a class="boton" href="${pageContext.request.contextPath}/clientes?accion=nuevo">Registrar nuevo cliente</a></p>

<%@ include file="/WEB-INF/jsp/pie.jspf" %>
