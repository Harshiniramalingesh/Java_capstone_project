package com.kovanlabs.capstoneproject.service;
import com.kovanlabs.capstoneproject.model.Product;
import com.kovanlabs.capstoneproject.utili.DBConnection;

import java.sql.*;
import java.util.*;
public class ProductService {
    public List<Product> getProducts(){

        List<Product> products = new ArrayList<>();

        String query = "SELECT * FROM products";

        try(Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query)){

            while(rs.next()){

                Product p = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price")
                );

                products.add(p);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return products;
    }
    public Product getProductById(int id) {

        String query = "SELECT * FROM products WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

}
