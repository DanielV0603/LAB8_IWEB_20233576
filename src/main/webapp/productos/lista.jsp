<%@page import="java.util.ArrayList" %>
<%@ page import="com.example.lab8.Beans.Producto" %>
<%@ page import="com.example.lab8.Beans.Usuario" %>
<%@ page import="com.example.lab8.Dto.ListaProductos" %>
<%@page contentType="text/html" pageEncoding="UTF-8" %>
<jsp:useBean id="listaProductos" type="java.util.ArrayList<com.example.lab8.Dto.ListaProductos>" scope="request"/>
<jsp:useBean id="usuarioLogueado" class="com.example.lab8.Beans.Usuario" type="Usuario" scope="session" />
<!DOCTYPE html>
<html>
    <head>
        <title>Lista Productos</title>
        <jsp:include page="../includes/headCss.jsp"></jsp:include>
    </head>
    <body>
        <div class='container'>
            <jsp:include page="../includes/navbar.jsp">
                <jsp:param name="currentPage" value="pro"/>
            </jsp:include>
            <div class="row mb-5 mt-4">
                <div class="col-md-7">
                    <h1>Lista de productos</h1>
                </div>
                <div class="col-md-5 col-lg-4 ms-auto my-auto text-md-end">
                    <a href="<%= request.getContextPath()%>/ProductoServlet?action=agregar" class="btn btn-primary">Agregar
                        nuevo producto</a>
                </div>
            </div>
            <% if (request.getParameter("msg") != null) {%>
            <div class="alert alert-success" role="alert"><%=request.getParameter("msg")%>
            </div>
            <% } %>
            <% if (request.getParameter("err") != null) {%>
            <div class="alert alert-danger" role="alert"><%=request.getParameter("err")%>
            </div>
            <% } %>
            <table class="table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Categoria</th>
                        <th>Precio</th>
                        <th>Stock</th>
                        <% if(usuarioLogueado != null && usuarioLogueado.getId_usuario() > 0) {%>
                        <th></th>
                        <% } %>
                    </tr>
                </thead>
                <tbody>
                    <%
                        for (ListaProductos p : listaProductos) {
                    %>
                    <tr>
                        <td><%= p.getId()%>
                        </td>
                        <td><%= p.getNombre()%>
                        </td>
                        <td><%= p.getCategoriaNombre()%>
                        </td>
                        <td><%= p.getPrecio()%>
                        </td>
                        <td><%= p.getStock()%>
                        </td>
                        <% if(usuarioLogueado != null && usuarioLogueado.getId_usuario() > 0) {%>
                        <td>
                            <form action="ProductoServlet" method="POST">
                                <input type="hidden" name="idProducto" value="<%=p.getId()%>">
                                <input type="hidden" name="action" value="anadirCarrito">
                                <button type="submit" class="btn btn-primary">Añadir al carrito</button>
                            </form>
                        </td>
                        <% } %>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
            <jsp:include page="../includes/footer.jsp"/>
        </div>
    </body>
</html>
