package service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    // Fetch all quiz folders
    public List<String[]> getAllQuizzes() {
        List<String[]> quizzes = new ArrayList<>();
        String sql = "SELECT id, folder_name FROM quizzes";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                quizzes.add(new String[]{
                        String.valueOf(rs.getInt("id")),
                        rs.getString("folder_name")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return quizzes;
    }

    // Get quizId by folder name
    public int getQuizIdByFolder(String folder) {
        int quizId = -1;
        String sql = "SELECT id FROM quizzes WHERE folder_name = ? LIMIT 1";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, folder);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                quizId = rs.getInt("id");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return quizId;
    }

    // Fetch questions by quizId
    public List<String[]> getQuestionsByQuizId(int quizId) {
        List<String[]> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE quiz_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, quizId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                questions.add(new String[]{
                        String.valueOf(rs.getInt("id")),
                        rs.getString("question_text"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_option")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return questions;
    }

    // Save quiz result
    public void saveResult(int studentId, int quizId, int score) {
        String sql = "INSERT INTO results(user_id, quiz_id, score, date_taken) VALUES (?, ?, ?, NOW())";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, studentId);
            pst.setInt(2, quizId);
            pst.setInt(3, score);
            pst.executeUpdate();

            System.out.println("Result saved!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Fetch student's past results
    public List<String[]> getStudentResults(int studentId) {
        List<String[]> results = new ArrayList<>();

        String sql = "SELECT q.folder_name, r.score, r.date_taken " +
                     "FROM results r " +
                     "JOIN quizzes q ON r.quiz_id = q.id " +
                     "WHERE r.user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, studentId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                results.add(new String[]{
                    rs.getString("folder_name"),
                    String.valueOf(rs.getInt("score")),
                    rs.getString("date_taken")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return results;
    }
    public boolean isValidStudent(int studentId) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT COUNT(*) FROM users WHERE id=? AND role='student'";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}