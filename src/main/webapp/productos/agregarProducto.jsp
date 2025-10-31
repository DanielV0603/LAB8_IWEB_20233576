<%@page import="java.util.ArrayList" %>
<%@ page import="com.example.lab8.Beans.Producto" %>
<%@page contentType="text/html" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Nuevo producto</title>
    <jsp:include page="../includes/headCss.jsp"></jsp:include>
</head>
<body>
<div class='container'>
    <jsp:include page="../includes/navbar.jsp">
        <jsp:param name="currentPage" value="emp"/>
    </jsp:include>
    <div class="row mb-4">
        <div class="col"></div>
        <div class="col-md-6">
            <h1 class='mb-3'>Nuevo usuario</h1>
            <hr>
            <form method="POST" action="ProductoServlet">
                <input type="hidden" name="action" value="agregar">
                <div class="mb-3">
                    <label class="form-label" for="id_categoria">Id categoría</label>
                    <input type="text" class="form-control form-control-sm" id="id_categoria" name="id_categoria">
                </div>
                <div class="mb-3">
                    <label class="form-label" for="nombre">Nombre</label>
                    <input type="text" class="form-control form-control-sm" id="nombre" name="nombre">
                </div>
                <div class="mb-3">
                    <label class="form-label" for="descripcion">Descripción</label>
                    <input type="text" class="form-control form-control-sm" id="descripcion" name="descripcion">
                </div>
                <div class="mb-3">
                    <label class="form-label" for="precio">Precio</label>
                    <input type="text" class="form-control form-control-sm" id="precio" name="precio">
                </div>
                <div class="mb-3">
                    <label class="form-label" for="stock">Stock</label>
                    <input type="text" class="form-control form-control-sm" id="stock" name="stock">
                </div>
                <a href="<%= request.getContextPath()%>/ProductoServlet" class="btn btn-danger">Cancelar</a>
                <input type="submit" value="Agregar" class="btn btn-primary"/>
            </form>
        </div>
        <div class="col"></div>
    </div>
</div>
<jsp:include page="../includes/footer.jsp"/>
</body>
</html>
