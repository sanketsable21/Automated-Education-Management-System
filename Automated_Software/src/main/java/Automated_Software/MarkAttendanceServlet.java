package Automated_Software;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MarkAttendanceServlet")
public class MarkAttendanceServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int subjectId = Integer.parseInt(request.getParameter("subject_id"));
        String course = request.getParameter("course");   // CSE / EXTC / AIML
        String dateStr = request.getParameter("date");

        java.sql.Date attendanceDate = java.sql.Date.valueOf(dateStr);

        Connection con = null;

        try {
            con = DBConnection.getConnection();

            // 🔹 Get all students of selected course
            PreparedStatement psStudents = con.prepareStatement(
                "SELECT student_id FROM student_accounts WHERE course=?");
            psStudents.setString(1, course);
            ResultSet rsStudents = psStudents.executeQuery();

            while (rsStudents.next()) {

                int studentId = rsStudents.getInt("student_id");

                // Checkbox status (PRESENT if checked else ABSENT)
                String status = request.getParameter("status_" + studentId);
                if (status == null) status = "ABSENT";

                // 🔍 Check if attendance already exists for that student, subject, date
                PreparedStatement psCheck = con.prepareStatement(
                    "SELECT attendance_id FROM attendance WHERE student_id=? AND subject_id=? AND date=?");
                psCheck.setInt(1, studentId);
                psCheck.setInt(2, subjectId);
                psCheck.setDate(3, attendanceDate);

                ResultSet rsCheck = psCheck.executeQuery();

                if (rsCheck.next()) {
                    // 🔁 Update existing record
                    PreparedStatement psUpdate = con.prepareStatement(
                        "UPDATE attendance SET status=? WHERE student_id=? AND subject_id=? AND date=?");
                    psUpdate.setString(1, status);
                    psUpdate.setInt(2, studentId);
                    psUpdate.setInt(3, subjectId);
                    psUpdate.setDate(4, attendanceDate);
                    psUpdate.executeUpdate();
                    psUpdate.close();
                } else {
                    // ➕ Insert new record
                    PreparedStatement psInsert = con.prepareStatement(
                        "INSERT INTO attendance (student_id, subject_id, date, status) VALUES (?,?,?,?)");
                    psInsert.setInt(1, studentId);
                    psInsert.setInt(2, subjectId);
                    psInsert.setDate(3, attendanceDate);
                    psInsert.setString(4, status);
                    psInsert.executeUpdate();
                    psInsert.close();
                }

                rsCheck.close();
                psCheck.close();
            }

            rsStudents.close();
            psStudents.close();

            response.sendRedirect("Attendance.jsp?msg=Attendance Saved Successfully");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("Attendance.jsp?msg=Error Saving Attendance");

        } finally {
            try { if (con != null) con.close(); } catch (Exception ignored) {}
        }
    }
}
