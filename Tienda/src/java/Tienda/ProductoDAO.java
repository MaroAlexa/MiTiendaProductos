/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tienda;

import TiendaDatabase.Database;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jessica
 */
    public class ProductoDAO {
    public List<Producto> getAllProductos() {
        try {
            List<Producto> productoList = new ArrayList<>();
            Database db = new Database();

            PreparedStatement pstmt =
                    db.getConnection().prepareStatement("SELECT * FROM productos;");

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Producto producto = new Producto();

                producto.setProductID(rs.getInt("ProductID"));
                producto.setNombre(rs.getString("Nombre"));
                producto.setPrecio(rs.getDouble("Precio"));
                producto.setStock(rs.getInt("Stock"));

                productoList.add(producto);
            }

            return productoList;

        } catch (SQLException ex) {
            System.getLogger(ProductoDAO.class.getName())
                    .log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }

    public void saveProducto(Producto producto) {
        try {
            Database db = new Database();

            PreparedStatement pstmt =
                    db.getConnection().prepareStatement(
                        "INSERT INTO productos (nombre, precio, stock) VALUES (?, ?, ?);"
                    );

            pstmt.setString(1, producto.getNombre());
            pstmt.setDouble(2, producto.getPrecio());
            pstmt.setInt(3, producto.getStock());

            pstmt.executeUpdate();

            db.Close();

        } catch (SQLException ex) {
            System.getLogger(ProductoDAO.class.getName())
                    .log(System.Logger.Level.ERROR, (String) null, ex);
        }
        }
    }
