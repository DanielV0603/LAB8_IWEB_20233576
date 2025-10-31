package com.example.lab8.Controllers;

import com.example.lab8.Beans.Usuario;
import com.example.lab8.Daos.CarritoDao;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "CarritoServlet", value = "/CarritoServlet")
public class CarritoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
        int idUsuario = usuario.getId_usuario();
        CarritoDao carritoDao = new CarritoDao();
        request.setAttribute("lista",carritoDao.getListaProductosCarrito(idUsuario));
        request.getRequestDispatcher("carrito/listaCarrito.jsp").forward(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
