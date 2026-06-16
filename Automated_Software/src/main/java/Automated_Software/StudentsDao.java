package Automated_Software;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentsDao {

    // ✅ Database Connection
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/university",
                "root",
                "your_password" 
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }

    // ✅ SAVE STUDENT
    public static int save(Students s) {
        int status = 0;
        try {
            Connection con = StudentsDao.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students(student_id, name, department, email, mobile) VALUES (?, ?, ?, ?, ?)"
            );

            // ⚠️ All varchar in DB → Use String setters
            ps.setString(1, s.getStudentID());
            ps.setString(2, s.getName());
            ps.setString(3, s.getDepartment());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getMobile());

            status = ps.executeUpdate();
            con.close();

            System.out.println("✅ Student saved successfully: " + s.getName());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return status;
    }


    public static int update(Students s) {
        int status = 0;
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE students SET name=?, department=?, email=?, mobile=? WHERE id=?"
            );
            ps.setString(1, s.getName());
            ps.setString(2, s.getDepartment());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getMobile());
            ps.setInt(5, s.getId());
            status = ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }



    // ✅ DELETE STUDENT
    public static int delete(int id) {
        int status = 0;
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id=?");
            ps.setInt(1, id);
            status = ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }


    public static List<Students> getAllStudents() {
        List<Students> list = new ArrayList<>();
        try {
            Connection con = StudentsDao.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Students s = new Students();
                s.setId(rs.getInt("id"));                    // primary key
                s.setStudentID(rs.getString("student_id"));  // if exists (varchar)
                s.setName(rs.getString("name"));
                s.setDepartment(rs.getString("department"));
                s.setEmail(rs.getString("email"));
                s.setMobile(rs.getString("mobile"));         // mobile as String (varchar)
                list.add(s);
            }
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }



 // ✅ GET STUDENT BY ID (Fix)
    public static Students getStudentsById(int id) {
        Students s = null;
        try {
            Connection con = StudentsDao.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Students();
                s.setId(rs.getInt("id"));
                s.setStudentID(rs.getString("student_id"));
                s.setName(rs.getString("name"));
                s.setDepartment(rs.getString("department"));
                s.setEmail(rs.getString("email"));
                s.setMobile(rs.getString("mobile"));
            }
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return s;
    }
    public static List<Students> searchStudents(String query) {
        List<Students> list = new ArrayList<>();
        try {
            Connection con = getConnection();
            
            // Try to detect if the query is numeric (for ID search)
            boolean isNumeric = query.matches("\\d+");
            
            PreparedStatement ps;
            if (isNumeric) {
                ps = con.prepareStatement(
                    "SELECT * FROM students WHERE id = ? OR studentID LIKE ? OR name LIKE ? OR department LIKE ?"
                );
                ps.setInt(1, Integer.parseInt(query));
                ps.setString(2, "%" + query + "%");
                ps.setString(3, "%" + query + "%");
                ps.setString(4, "%" + query + "%");
            } else {
                ps = con.prepareStatement(
                    "SELECT * FROM students WHERE studentID LIKE ? OR name LIKE ? OR department LIKE ?"
                );
                ps.setString(1, "%" + query + "%");
                ps.setString(2, "%" + query + "%");
                ps.setString(3, "%" + query + "%");
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Students s = new Students();
                s.setId(rs.getInt("id"));
                s.setStudentID(rs.getString("studentID"));
                s.setName(rs.getString("name"));
                s.setDepartment(rs.getString("department"));
                s.setEmail(rs.getString("email"));
                s.setMobile(rs.getString("mobile"));
                list.add(s);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


}
