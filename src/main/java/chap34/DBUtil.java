package chap34;

import java.sql.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DBUtil {
    private final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private final String URL = "jdbc:mysql://localhost:3306/course_registration";
    private Connection conn;

    public void connect(String user, String pass) throws Exception {
        Class.forName(DRIVER);
        conn = DriverManager.getConnection(URL, user, pass);
    }

    public boolean studentExists(String studentID) throws SQLException {
        String sql = "SELECT studentID FROM Students WHERE studentID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentID);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }

    public ObservableList<Course> getMyCourses(String studentID) throws SQLException {
        return queryCourses("SELECT c.courseID, c.title FROM Course c JOIN Enrollment e ON e.courseID = c.courseID WHERE e.studentID = ?", studentID);
    }

    public ObservableList<Course> getAvailableCourses(String studentID) throws SQLException {
        return queryCourses("SELECT courseID, title FROM Course WHERE courseID NOT IN (SELECT courseID FROM Enrollment WHERE studentID = ?)", studentID);
    }

    private ObservableList<Course> queryCourses(String sql, String studentID) throws SQLException {
        ObservableList<Course> list = FXCollections.observableArrayList();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(new Course(rs.getString("courseID"), rs.getString("title")));
            }
        }
        return list;
    }

    public void addCourse(String studentID, String courseID) throws SQLException {
        update("INSERT INTO Enrollment (studentID, courseID, enrolledAt) VALUES (?, ?, NOW())", studentID, courseID);
    }

    public void deleteCourse(String studentID, String courseID) throws SQLException {
        update("DELETE FROM Enrollment WHERE studentID = ? AND courseID = ?", studentID, courseID);
    }

    private void update(String sql, String studentID, String courseID) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentID);
            ps.setString(2, courseID);
            ps.executeUpdate();
        }
    }

    public void close() throws SQLException {
        if (conn != null) conn.close();
    }
}
