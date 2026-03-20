package service;

import java.sql.*;

public class QuizService {

    public void addQuiz(String q, String o1, String o2, String o3, String o4, String ans) {
        try(Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO quiz(question, option1, option2, option3, option4, answer) VALUES(?,?,?,?,?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, q);
            pst.setString(2, o1);
            pst.setString(3, o2);
            pst.setString(4, o3);
            pst.setString(5, o4);
            pst.setString(6, ans);

            pst.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}