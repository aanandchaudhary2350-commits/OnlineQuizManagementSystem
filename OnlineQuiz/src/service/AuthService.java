package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import service.DBConnection;

import model.User;

public class AuthService {

	public User login(String email, String password) {
	    try (Connection conn = DBConnection.getConnection()) {
	    	String sql = "SELECT * FROM users WHERE email = ? AND password = ? AND status='approved'";	        PreparedStatement pst = conn.prepareStatement(sql);
	        pst.setString(1, email);
	        pst.setString(2, password);
	        ResultSet rs = pst.executeQuery();

	        if (rs.next()) {
	            User user = new User();
	            user.setId(rs.getInt("id"));
	            user.setFullname(rs.getString("fullname"));
	            user.setEmail(rs.getString("email"));
	            user.setRole(rs.getString("role"));
	            user.setCollegeId(rs.getString("college_id"));
	            return user;
	        }
	    } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // if login fails
    }
	
	// RESET PASSWORD METHOD (now correctly outside login)
    public boolean resetPassword(String email, String newPassword) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE users SET password = ? WHERE email = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, newPassword);
            pst.setString(2, email);
            int updated = pst.executeUpdate();
            return updated > 0; // returns true if a row was updated
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}