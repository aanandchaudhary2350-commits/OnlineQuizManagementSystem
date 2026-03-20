package service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.User;

public class AdminService {

    public List<User> getPendingStudents() {
        List<User> list = new ArrayList<>();
        try(Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM users WHERE role='student' AND status='pending'";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while(rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setFullname(rs.getString("fullname"));
                u.setEmail(rs.getString("email"));
                u.setCollegeId(rs.getString("college_id"));
                list.add(u);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void approveStudent(int id) {
        try(Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE users SET status='approved' WHERE id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch(SQLException e) { e.printStackTrace(); }
    }

    public void declineStudent(int id) {
        try(Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM users WHERE id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch(SQLException e) { e.printStackTrace(); }
    }
}