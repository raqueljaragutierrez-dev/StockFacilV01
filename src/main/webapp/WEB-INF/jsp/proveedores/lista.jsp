


<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../comun/encabezado.jsp" %>
<div class="d-flex justify-content-between align-items-center mb-3">
    <h1 class="h3">Proveedores</h1><%-- muestra el encabezado de la pagina--%>
    <a class="btn btn-primary" href="proveedores?accion=nuevo">Nuevo proveedor</a><%-- abre el formulario para registrar un proveedor--%>
</div>
<table class="table table-striped bg-white">
    <thead>
        <tr><th>Nombre</th><th>Cedula Juridica</th><th>Telefono</th><th>Correo</th><th>Estado</th><th></th>
        </tr>
    </thead>

    <tbody
        <c:forEach var="p" items="${proveedores}">
            <tr>
                <td>${p.nombre}</td>
                <td>${p.cedulaJuridica}</td>
                <td>${p.telefono}</td>
                <td>${p.correo}</td>
                <td><c:out value="${p.activo ? 'Activo' : 'Inactivo'}"/></td>
                <td>
                    <a class="btn btn-sm btn-outline-secondary"
                       href="proveedores?accion=editar&id=${p.idProveedor}">
                        Editar
                    </a>

                    <c:if test="${p.activo}">
                        <form action="proveedores" method="post"
                              style="display:inline;"
                              onsubmit="return confirm('¿Está seguro de desactivar este proveedor?');">

                            <input type="hidden" name="accion" value="desactivar"><%-- cuando se envia la opcion de desactivar--%>
                            <input type="hidden" name="id" value="${p.idProveedor}">

                            <button type="submit" class="btn btn-sm btn-outline-danger">
                                Desactivar
                            </button>
                        </form>
                    </c:if>
                </td>
            </tr>
        </c:forEach>

        <c:if test="${empty proveedores}">
            <tr>
                <td colspan="6" class="text-center">
                    No hay proveedores registrados.
                </td>
            </tr>
        </c:if>

    </tbody>

</table>
<%@ include file="../comun/pie.jsp" %>