package com.example.lab8.Daos;

import com.example.lab8.Dto.ListaCarritoDto;
import com.example.lab8.Dto.ListaProductos;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;

public class CarritoDao extends DaoBase{
    public void agregarCarrito(int idUsuario,int idProducto, int cantidad) {
        String sql= "insert into carrito_item(id_usuario,id_producto,cantidad) Values\n" +
                "\t(?,?,?) ON DUPLICATE KEY UPDATE cantidad = cantidad + VALUES(cantidad);";
        try (Connection conn = this.getConection();
             PreparedStatement pstmt = conn.prepareStatement(sql);) {
            pstmt.setInt(1, idUsuario);
            pstmt.setInt(2, idProducto);
            pstmt.setInt(3, cantidad);
            pstmt.executeUpdate();
        }
        catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    public ArrayList<ListaCarritoDto> getListaProductosCarrito(int idUsuario){
        ArrayList<ListaCarritoDto> lista = new ArrayList<ListaCarritoDto>();
        String sql = "select ca.id_item, ca.id_producto, p.nombre, u.nombres, p.precio, ca.cantidad, p.precio*ca.cantidad as 'subtotal' from carrito_item ca\n" +
                "inner join producto p on ca.id_producto = p.id_producto\n" +
                "inner join usuario u on ca.id_usuario = u.id_usuario\n" +
                "where u.id_usuario=? ";
        try (Connection conn = this.getConection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idUsuario);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {
                    ListaCarritoDto c = new ListaCarritoDto();
                    c.setIdItem(rs.getInt(1));
                    c.setIdProducto(rs.getInt(2));
                    c.setNombreProducto(rs.getString(3));
                    c.setNombreUsuario(rs.getString(4));
                    c.setPrecioUnit(rs.getBigDecimal(5));
                    c.setCantidad(rs.getInt(6));
                    c.setSubtotal(rs.getBigDecimal(7));
                    lista.add(c);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }
}
