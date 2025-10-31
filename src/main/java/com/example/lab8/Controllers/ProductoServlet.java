package com.example.lab8.Controllers;

import com.example.lab8.Beans.Categoria;
import com.example.lab8.Beans.Producto;
import com.example.lab8.Beans.Usuario;
import com.example.lab8.Daos.CarritoDao;
import com.example.lab8.Daos.ProductoDao;
import com.example.lab8.Dto.ListaProductos;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;

@WebServlet(name = "ProductoServlet", value = "/ProductoServlet")
public class ProductoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ProductoDao productoDao = new ProductoDao();

        String action = request.getParameter("action") == null ? "lista" : request.getParameter("action");
        RequestDispatcher view;

        switch (action){
            case "lista":
                request.setAttribute("listaProductos",productoDao.getListaProductos());
                view = request.getRequestDispatcher("productos/lista.jsp");
                view.forward(request, response);
                break;
            case "agregar":
                view = request.getRequestDispatcher("productos/agregarProducto.jsp");
                view.forward(request, response);
                break;

        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
        int idUsuario = usuario.getId_usuario();
        String action = request.getParameter("action");
        CarritoDao carritoDao = new CarritoDao();
        ProductoDao productoDao = new ProductoDao();

        switch (action){
            case "agregar":
                Producto producto = new Producto();
                int id_categoria= Integer.parseInt(request.getParameter("id_categoria"));
                Categoria categoria = productoDao.getCategoria(id_categoria);
                producto.setId_categoria(categoria);
                producto.setNombre(request.getParameter("nombre"));
                producto.setDescripcion(request.getParameter("descripcion"));
                producto.setPrecio(new BigDecimal(request.getParameter("precio")));
                producto.setStock(Integer.parseInt(request.getParameter("stock")));

                try {
                    productoDao.crearProducto(producto);
                    response.sendRedirect("ProductoServlet?msg=Producto creado exitosamente");
                } catch (SQLException ex) {
                    response.sendRedirect("ProductoServlet?err=Error al crear producto");
                }
                break;
            case "anadirCarrito":
                int idProducto = Integer.parseInt(request.getParameter("idProducto"));
                int cantidad = 1;
                carritoDao.agregarCarrito(idUsuario,idProducto,cantidad);
                response.sendRedirect("ProductoServlet?msg=Producto añadido");
                break;
        }

    }
}
