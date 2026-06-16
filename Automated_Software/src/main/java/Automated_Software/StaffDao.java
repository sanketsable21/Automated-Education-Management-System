package Automated_Software;

import java.sql.*;
import java.util.*;

public class StaffDao {

	public static Connection getConnection() {
	    Connection con = null;
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        con = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/university", "root", "your_password");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return con;
	}


    // ✅ Add Staff
    public static int save(Staff s) {
        int status = 0;
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO staff (name, department, designation, email, mobile) VALUES (?, ?, ?, ?, ?)");
            ps.setString(1, s.getName());
            ps.setString(2, s.getDepartment());
            ps.setString(3, s.getDesignation());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getMobile());
            status = ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    public static List<Staff> getAllStaff() {
        List<Staff> list = new ArrayList<>();
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM staff ORDER BY staffID DESC");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Staff s = new Staff();
                s.setStaffID(rs.getInt("staffID"));
                s.setName(rs.getString("name"));
                s.setDepartment(rs.getString("department"));
                s.setDesignation(rs.getString("designation"));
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

    // ✅ Get Single Staff by ID
    public static Staff getStaffById(int staffID) {
        Staff s = new Staff();
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM staff WHERE staffID=?");
            ps.setInt(1, staffID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                s.setStaffID(rs.getInt("staffID"));
                s.setName(rs.getString("name"));
                s.setDepartment(rs.getString("department"));
                s.setDesignation(rs.getString("designation"));
                s.setEmail(rs.getString("email"));
                s.setMobile(rs.getString("mobile"));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return s;
    }

    // ✅ Update Staff
    public static int updateStaff(Staff s) {
        int status = 0;
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE staff SET name=?, department=?, designation=?, email=?, mobile=? WHERE staffID=?");
            ps.setString(1, s.getName());
            ps.setString(2, s.getDepartment());
            ps.setString(3, s.getDesignation());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getMobile());
            ps.setInt(6, s.getStaffID());
            status = ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // ✅ Delete Staff
    public static int deleteStaff(int staffID) {
        int status = 0;
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM staff WHERE staffID=?");
            ps.setInt(1, staffID);
            status = ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // ✅ Search Staff
    public static List<Staff> searchStaff(String query) {
        List<Staff> list = new ArrayList<>();
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM staff WHERE name LIKE ? OR department LIKE ? OR email LIKE ?");
            ps.setString(1, "%" + query + "%");
            ps.setString(2, "%" + query + "%");
            ps.setString(3, "%" + query + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Staff s = new Staff();
                s.setStaffID(rs.getInt("staffID"));
                s.setName(rs.getString("name"));
                s.setDepartment(rs.getString("department"));
                s.setDesignation(rs.getString("designation"));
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
