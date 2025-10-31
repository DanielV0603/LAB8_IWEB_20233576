package com.example.lab8.Daos;

import com.example.lab8.Beans.Categoria;
import com.example.lab8.Beans.Producto;
import com.example.lab8.Dto.ListaCarritoDto;
import com.example.lab8.Dto.ListaProductos;

import java.sql.*;
import java.util.ArrayList;

public class ProductoDao extends DaoBase{
    public ArrayList<ListaProductos> getListaProductos(){
        ArrayList<ListaProductos> lista = new ArrayList<ListaProductos>();
        String sql = "select p.id_producto, p.nombre, c.nombre, p.precio, (p.stock - IFNULL(SUM(ca.cantidad), 0)) AS stock_calculado\n" +
                "from producto p\n" +
                "inner join categoria c on p.id_categoria=c.id_categoria\n" +
                "left join carrito_item ca on p.id_producto=ca.id_producto\n" +
                "GROUP BY \n" +
                "    p.id_producto";
        try (Connection conn = this.getConection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                ListaProductos p = new ListaProductos();
                p.setId(rs.getInt(1));
                p.setNombre(rs.getString(2));
                p.setCategoriaNombre(rs.getString(3));
                p.setPrecio(rs.getBigDecimal(4));
                p.setStock(rs.getInt(5));
                lista.add(p);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return lista;
    }

    public void crearProducto(Producto producto) throws SQLException {

        String sql = "INSERT INTO producto (id_categoria, nombre, descripcion, precio, stock) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = this.getConection();
             PreparedStatement pstmt = conn.prepareStatement(sql);) {
            pstmt.setInt(1, producto.getId_categoria().getId_categoria());
            pstmt.setString(2, producto.getNombre());
            pstmt.setString(3, producto.getDescripcion());
            pstmt.setBigDecimal(4, producto.getPrecio());
            pstmt.setInt(5, producto.getStock());
            pstmt.executeUpdate();
        }
    }
    public Categoria getCategoria(int id_categoria){
        Categoria categoria = null;
        String sql = "select * from categoria where id_categoria = ? ";

        try (Connection conn = this.getConection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id_categoria);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {
                    categoria = new Categoria();
                    categoria.setId_categoria(rs.getInt(1));
                    categoria.setNombre(rs.getString(2));
                    categoria.setDescripcion(rs.getString(3));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return categoria;
    }

}
