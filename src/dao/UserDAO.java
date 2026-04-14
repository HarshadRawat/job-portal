package dao;

import util.DBConnection;
import java.sql.*;

public class UserDAO {

    public boolean register(String name, String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, "USER");

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public int login(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT id FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id"); // return user_id
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1; // login failed
    }

    public boolean isUserExists(String email) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM users WHERE email=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}