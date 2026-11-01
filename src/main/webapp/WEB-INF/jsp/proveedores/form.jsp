<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../comun/encabezado.jsp" %>

<%-- Título del formulario --%>
<h1 class="h3 mb-3">
    <c:out value="${proveedor.idProveedor == 0 ? 'Nuevo proveedor' : 'Editar proveedor'}"/>
</h1>

<%-- Mostrar los mensajes de error --%>
<c:if test="${not empty errores}">
    <div class="alert alert-danger">
        <c:forEach var="e" items="${errores}">
            <div><c:out value="${e}"/></div>
        </c:forEach>
    </div>
</c:if>

<%-- Formulario para crear o editar proveedores --%>
<form method="post" action="proveedores" class="card card-body" style="max-width: 560px">
    <input type="hidden" name="accion" value="guardar"><%-- la opcion de guardar --%>
    <input type="hidden" name="idProveedor" value="${proveedor.idProveedor}">
    
     <%-- Campo para el nombre --%>
    <label class="form-label" for="nombre">Nombre</label>
    <input class="form-control mb-3"
           type="text"
           id="nombre"
           name="nombre"
           maxlength="100"
           required
           value="<c:out value='${proveedor.nombre}'/>">
    
      <%-- Campo para la cédula jurídica --%>
    <label class="form-label" for="cedulaJuridica">Cédula jurídica</label>
    <input class="form-control mb-3"
           type="text"
           id="cedulaJuridica"
           name="cedulaJuridica"
           maxlength="20"
           required
           value="<c:out value='${proveedor.cedulaJuridica}'/>">
    
        <%-- Campo para el teléfono --%>
    <label class="form-label" for="telefono">Teléfono</label>
    <input class="form-control mb-3"
           type="text"
           id="telefono"
           name="telefono"
           maxlength="8"
           value="<c:out value='${proveedor.telefono}'/>">
    
     <%-- Campo para el correo electrónico --%>
    <label class="form-label" for="correo">Correo electrónico</label>
    <input class="form-control mb-3"
           type="text"
           id="correo"
           name="correo"
           maxlength="100"
           value="<c:out value='${proveedor.correo}'/>">
    
     <%-- Mostrar la casilla Activo solamente al editar --%>
    <c:if test="${proveedor.idProveedor != 0}">
        <div class="form-check mb-3">
            <input class="form-check-input"
                   type="checkbox"
                   name="activo"
                   id="activo"
                   ${proveedor.activo ? 'checked' : ''}>

            <label class="form-check-label" for="activo">Activo</label>
        </div>
    </c:if>
    
        <%-- Botones del formulario --%>
    <div>
        <button type="submit" class="btn btn-primary">Guardar</button>
        <a class="btn btn-link" href="proveedores">Cancelar</a>
    </div>

</form>

<%@ include file="../comun/pie.jsp" %>