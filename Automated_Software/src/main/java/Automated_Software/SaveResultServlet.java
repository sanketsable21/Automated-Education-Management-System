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

@WebServlet("/SaveResultServlet")
public class SaveResultServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int subjectId = Integer.parseInt(request.getParameter("subject_id"));
        String examType = request.getParameter("exam_type");
        int maxMarks = Integer.parseInt(request.getParameter("max_marks"));

        String[] studentIds = request.getParameterValues("student_id");
        String[] obtainedMarksArr = request.getParameterValues("obtained_marks");

        Connection con = null;

        try {
            con = DBConnection.getConnection();

            for (int i = 0; i < studentIds.length; i++) {

                int studentId = Integer.parseInt(studentIds[i]);
                int obtainedMarks = Integer.parseInt(obtainedMarksArr[i]);

                // 🎯 Calculate percentage
                double percentage = (obtainedMarks * 100.0) / maxMarks;

                // 🎯 Decide grade & remark
                String grade, remark;

                if (percentage >= 90) {
                    grade = "O";
                    remark = "Outstanding";
                } else if (percentage >= 80) {
                    grade = "A+";
                    remark = "Excellent";
                } else if (percentage >= 70) {
                    grade = "A";
                    remark = "Very Good";
                } else if (percentage >= 60) {
                    grade = "B+";
                    remark = "Good";
                } else if (percentage >= 50) {
                    grade = "B";
                    remark = "Above Average";
                } else if (percentage >= 40) {
                    grade = "C";
                    remark = "Pass";
                } else {
                    grade = "F";
                    remark = "Fail";
                }

                // 🔍 Check if result already exists
                PreparedStatement psCheck = con.prepareStatement(
                        "SELECT result_id FROM results WHERE student_id=? AND subject_id=? AND exam_type=?");
                psCheck.setInt(1, studentId);
                psCheck.setInt(2, subjectId);
                psCheck.setString(3, examType);
                ResultSet rs = psCheck.executeQuery();

                if (rs.next()) {
                    // 🔁 Update existing result
                    PreparedStatement psUpdate = con.prepareStatement(
                        "UPDATE results SET obtained_marks=?, max_marks=?, percentage=?, grade=?, remark=? " +
                        "WHERE student_id=? AND subject_id=? AND exam_type=?");

                    psUpdate.setInt(1, obtainedMarks);
                    psUpdate.setInt(2, maxMarks);
                    psUpdate.setDouble(3, percentage);
                    psUpdate.setString(4, grade);
                    psUpdate.setString(5, remark);
                    psUpdate.setInt(6, studentId);
                    psUpdate.setInt(7, subjectId);
                    psUpdate.setString(8, examType);

                    psUpdate.executeUpdate();
                    psUpdate.close();
                } else {
                    // ➕ Insert new result
                    PreparedStatement psInsert = con.prepareStatement(
                        "INSERT INTO results (student_id, subject_id, exam_type, obtained_marks, max_marks, percentage, grade, remark) " +
                        "VALUES (?,?,?,?,?,?,?,?)");

                    psInsert.setInt(1, studentId);
                    psInsert.setInt(2, subjectId);
                    psInsert.setString(3, examType);
                    psInsert.setInt(4, obtainedMarks);
                    psInsert.setInt(5, maxMarks);
                    psInsert.setDouble(6, percentage);
                    psInsert.setString(7, grade);
                    psInsert.setString(8, remark);

                    psInsert.executeUpdate();
                    psInsert.close();
                }

                rs.close();
                psCheck.close();
            }

            response.sendRedirect("AddResults.jsp?msg=Results Saved Successfully");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("AddResults.jsp?msg=Error Saving Results");

        } finally {
            try { if (con != null) con.close(); } catch (Exception ignored) {}
        }
    }
}
