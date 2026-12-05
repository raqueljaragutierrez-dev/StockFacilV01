

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../comun/encabezado.jsp" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h1 class="h3">Productos</h1>
    <%--si la sesion es de admin puede crear el nuevo producto--%>
    <c:if test="${sessionScope.usuario.rol == 'ADMIN'}">
    <a class="btn btn-primary" href="productos?accion=nuevo">Nuevo producto</a>
    </c:if>
</div>
<!-- Filtro por categoría -->
<form method="get" action="productos" class="card card-body mb-3">
    <label for="idCategoria" class="form-label">
        Buscar por categoría
    </label>
    <div class="row g-2">
        <div class="col-md-5">
            <select class="form-select" name="idCategoria" id="idCategoria">
                <option value="">Todas las categorías</option>
                <c:forEach var="cat" items="${categorias}">
                    <option value="${cat.idCategoria}"
                            ${idCategoriaSeleccionada == cat.idCategoria.toString() ? 'selected' : ''}>
                        <c:out value="${cat.nombre}"/>
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="col-auto">
            <button type="submit" class="btn btn-primary">
                Buscar
            </button>

            <a href="productos" class="btn btn-outline-secondary">
                Limpiar
            </a>
        </div>
    </div>
</form>
<!-- Tabla de productos -->
<table class="table table-striped bg-white">
    <thead>
        <tr><th>Código</th><th>Nombre</th><th>Categoría</th><th class="text-end">Precio</th><th class="text-end">Stock</th><th>Estado</th><th></th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="p" items="${productos}">
            <tr class="${p.stockBajo && p.activo ? 'table-warning' : ''}">
                <td><c:out value="${p.codigo}"/></td>
                <td><c:out value="${p.nombre}"/></td>
                <td><c:out value="${p.nombreCategoria}"/></td>
                <td class="text-end">₡${p.precio}</td>

                <td class="text-end">
                    ${p.stock}
                    <c:if test="${p.stockBajo}">
                        <span class="badge text-bg-warning">bajo</span>
                    </c:if>
                </td>

                <td>${p.activo ? 'Activo' : 'Inactivo'}</td>
                 <%--solo si es administrador puede realizar esos cambios--%>
                <td class="text-end">
                    <c:if test="${sessionScope.usuario.rol == 'ADMIN'}">
                    <a class="btn btn-sm btn-outline-secondary"
                       href="productos?accion=editar&id=${p.idProducto}">Editar
                    </a>
                    <c:if test="${p.activo}">
                        <form method="post" action="productos" class="d-inline"
                              onsubmit="return confirm('¿Desactivar este producto?')">
                            <input type="hidden" name="accion" value="desactivar">
                            <input type="hidden" name="id" value="${p.idProducto}">
                            <button class="btn btn-sm btn-outline-danger">Desactivar
                            </button>
                        </form>
                    </c:if>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty productos}">
            <tr>
                <td colspan="7" class="text-center">
                    No hay productos para la categoría seleccionada.
                </td>
            </tr>
        </c:if>
    </tbody>
</table>

<%@ include file="../comun/pie.jsp" %>
