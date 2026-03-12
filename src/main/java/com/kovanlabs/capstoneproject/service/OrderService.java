package com.kovanlabs.capstoneproject.service;

import com.kovanlabs.capstoneproject.utili.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class OrderService {
    public void saveOrder(String username,double total){

        String query = "INSERT INTO orders(username,total) VALUES (?,?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query)){

            ps.setString(1,username);
            ps.setDouble(2,total);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
