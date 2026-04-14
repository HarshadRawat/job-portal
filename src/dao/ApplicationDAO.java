package dao;

import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {

    public boolean applyJob(int userId, int jobId, String resume) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO applications(user_id, job_id, resume_text) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            ps.setString(3, resume);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String> getApplications(int userId) {
        List<String> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM applications WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add("Job ID: " + rs.getInt("job_id") +
                        " | Resume: " + rs.getString("resume_text"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}