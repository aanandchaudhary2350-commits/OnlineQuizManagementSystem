package service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminQuizService {

    // Create folder (quiz)
    public void createQuizFolder(String quizName, String folderName) {
        String sql = "INSERT INTO quizzes(name, folder_name) VALUES(?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, quizName);
            pst.setString(2, folderName);
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Add question inside folder
    public void addQuestion(int quizId, String question, String a, String b, String c, String d, String correct) {
        String sql = "INSERT INTO questions(quiz_id, question_text, option_a, option_b, option_c, option_d, correct_option) "
                   + "VALUES(?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, quizId);
            pst.setString(2, question);
            pst.setString(3, a);
            pst.setString(4, b);
            pst.setString(5, c);
            pst.setString(6, d);
            pst.setString(7, correct);
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get all folders
    public List<String> getAllFolders() {
        List<String> folders = new ArrayList<>();
        String sql = "SELECT DISTINCT folder_name FROM quizzes";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                folders.add(rs.getString("folder_name"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return folders;
    }

    public int getQuizIdByFolder(String folder) {
        String sql = "SELECT id FROM quizzes WHERE folder_name=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, folder);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // if not found
    }
    
    public List<String[]> getQuestionsByQuizId(int quizId) {
        List<String[]> list = new ArrayList<>();

        String sql = "SELECT * FROM questions WHERE quiz_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, quizId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String[] row = new String[7];
                row[0] = rs.getString("id");
                row[1] = rs.getString("question_text");
                row[2] = rs.getString("option_a");
                row[3] = rs.getString("option_b");
                row[4] = rs.getString("option_c");
                row[5] = rs.getString("option_d");
                row[6] = rs.getString("correct_option");

                list.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public void deleteQuestion(int id) {
        String sql = "DELETE FROM questions WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateFullQuestion(int id, String question, String a, String b, String c, String d, String correct) {
        String sql = "UPDATE questions SET question_text=?, option_a=?, option_b=?, option_c=?, option_d=?, correct_option=? WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setString(1, question);
            pst.setString(2, a);
            pst.setString(3, b);
            pst.setString(4, c);
            pst.setString(5, d);
            pst.setString(6, correct);
            pst.setInt(7, id);

            pst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}