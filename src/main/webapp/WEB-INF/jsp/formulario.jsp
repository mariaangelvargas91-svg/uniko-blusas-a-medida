<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- editando: true si el cliente ya existe; reenvio: true si el formulario vuelve por un error de validación --%>
<c:set var="editando" value="${cliente.idCliente > 0}"/>
<c:set var="reenvio" value="${param.accion == 'guardar'}"/>
<c:set var="titulo" value="${editando ? 'Editar cliente' : 'Registrar cliente'}"/>
<%@ include file="/WEB-INF/jsp/encabezado.jspf" %>

<h1><c:out value="${titulo}"/></h1>

<c:if test="${not empty error}">
    <div class="mensaje error"><c:out value="${error}"/></div>
</c:if>

<%-- Formulario con método POST --%>
<form action="${pageContext.request.contextPath}/clientes" method="post" class="formulario">
    <input type="hidden" name="accion" value="guardar">
    <input type="hidden" name="idCliente" value="<c:out value='${cliente.idCliente}'/>">

    <fieldset>
        <legend>Datos personales</legend>
        <label>Nombre *
            <input type="text" name="nombre" maxlength="60" required
                   value="<c:out value='${reenvio ? param.nombre : cliente.nombre}'/>">
        </label>
        <label>Apellido *
            <input type="text" name="apellido" maxlength="60" required
                   value="<c:out value='${reenvio ? param.apellido : cliente.apellido}'/>">
        </label>
        <label>Teléfono
            <input type="text" name="telefono" maxlength="15"
                   value="<c:out value='${reenvio ? param.telefono : cliente.telefono}'/>">
        </label>
        <label>Correo
            <input type="email" name="correo" maxlength="80"
                   value="<c:out value='${reenvio ? param.correo : cliente.correo}'/>">
        </label>
    </fieldset>

    <fieldset>
        <legend>Medidas (cm)</legend>
        <label>Busto *
            <input type="number" name="busto" step="0.1" min="1" max="200" required
                   value="<c:out value='${reenvio ? param.busto : (editando ? cliente.busto : "")}'/>">
        </label>
        <label>Cintura *
            <input type="number" name="cintura" step="0.1" min="1" max="200" required
                   value="<c:out value='${reenvio ? param.cintura : (editando ? cliente.cintura : "")}'/>">
        </label>
        <label>Cadera *
            <input type="number" name="cadera" step="0.1" min="1" max="200" required
                   value="<c:out value='${reenvio ? param.cadera : (editando ? cliente.cadera : "")}'/>">
        </label>
        <label>Largo de blusa *
            <input type="number" name="largoBlusa" step="0.1" min="1" max="200" required
                   value="<c:out value='${reenvio ? param.largoBlusa : (editando ? cliente.largoBlusa : "")}'/>">
        </label>
        <label>Ancho de hombro *
            <input type="number" name="anchoHombro" step="0.1" min="1" max="200" required
                   value="<c:out value='${reenvio ? param.anchoHombro : (editando ? cliente.anchoHombro : "")}'/>">
        </label>
        <label>Largo de manga *
            <input type="number" name="largoManga" step="0.1" min="1" max="200" required
                   value="<c:out value='${reenvio ? param.largoManga : (editando ? cliente.largoManga : "")}'/>">
        </label>
    </fieldset>

    <p>
        <button type="submit" class="boton">
            <c:out value="${editando ? 'Guardar cambios' : 'Registrar cliente'}"/>
        </button>
        <a class="boton secundario" href="${pageContext.request.contextPath}/clientes">Cancelar</a>
    </p>
</form>

<%@ include file="/WEB-INF/jsp/pie.jspf" %>
