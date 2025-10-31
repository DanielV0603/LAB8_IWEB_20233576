<%@page import="java.util.ArrayList" %>
<%@ page import="com.example.lab8.Dto.ListaCarritoDto" %>
<%@page contentType="text/html" pageEncoding="UTF-8" %>
<jsp:useBean id="lista" type="java.util.ArrayList<com.example.lab8.Dto.ListaCarritoDto>" scope="request"/>
<!DOCTYPE html>
<html>
<head>
    <title>Lista Carrito</title>
    <jsp:include page="/includes/headCss.jsp"></jsp:include>
</head>
<body>
<div class='container'>
    <jsp:include page="/includes/navbar.jsp">
        <jsp:param name="currentPage" value="car"/>
    </jsp:include>
    <div class="row mb-5 mt-4">
        <div class="col-md-7">
            <h1>Carrito</h1>
        </div>
    </div>
    <div class="row">
        <div class="col-4">
            <table class="table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Id producto</th>
                    <th>Nombre producto</th>
                    <th>Nombre usuario</th>
                    <th>Precio unitario</th>
                    <th>Cantidad</th>
                    <th>Subtotal</th>
                </tr>
                </thead>
                <tbody>
                <%
                    for (ListaCarritoDto c : lista) {
                %>
                <tr>
                    <td><%= c.getIdItem()%>
                    </td>
                    <td><%= c.getIdProducto()%>
                    </td>
                    <td><%= c.getNombreProducto()%>
                    </td>
                    <td><%= c.getNombreUsuario()%>
                    </td>
                    <td><%= c.getPrecioUnit()%>
                    </td>
                    <td><%= c.getCantidad()%>
                    </td>
                    <td><%= c.getSubtotal()%>
                    </td>
                </tr>
                <%} %>
                </tbody>
            </table>
        </div>
    </div>


    <jsp:include page="/includes/footer.jsp"/>
</div>
</body>
</html>
