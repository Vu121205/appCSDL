package qlsv;

import java.sql.*;
import java.util.*;


public class StudentDAO {
    public static List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try (Connection conn = ConnectedDatabase.connectDatabase()) {
            String sql = "SELECT * FROM students";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("class_name")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void insertStudent(Student s) {
        try (Connection conn = ConnectedDatabase.connectDatabase()) {
            String sql = "INSERT INTO students(name, age, class_name) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getClassName());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent(Student s) {
        try (Connection conn = ConnectedDatabase.connectDatabase()) {
            String sql = "UPDATE students SET name=?, age=?, class_name=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getClassName());
            ps.setInt(4, s.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent(int id) {
        try (Connection conn = ConnectedDatabase.connectDatabase()) {
            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Student> searchStudent(String keyword) {
        List<Student> list = new ArrayList<>();
        try (Connection conn = ConnectedDatabase.connectDatabase()) {
            String sql = "SELECT * FROM students WHERE name LIKE ? OR class_name LIKE ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("class_name")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}