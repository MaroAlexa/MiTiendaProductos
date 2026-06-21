/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TiendaTipoProduct;

import TiendaDatabase.Database;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

/**
 *
 * @author Jessica
 */
public class TipoProductDAO {

    public List<TipoProduct> getAll() {
        try {
            List<TipoProduct> TipoProductList = new ArrayList<>();
            Database db = new Database();
            PreparedStatement pstmt = db.getConnection().prepareStatement("SELECT * FROM TiposProducto;");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                TipoProduct product = new TipoProduct();
                product.setId(rs.getInt("id"));
                product.setCategoria(rs.getString("categoria"));
            }

            return TipoProductList;

        } catch (SQLException ex) {
            System.getLogger(TipoProductDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }
}

