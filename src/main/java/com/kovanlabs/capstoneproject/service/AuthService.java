package com.kovanlabs.capstoneproject.service;
import com.kovanlabs.capstoneproject.utili.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class AuthService {
    public boolean login(String username,String password) {

        String query = "SELECT * FROM users WHERE username=? AND password=?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return true;
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }
}
