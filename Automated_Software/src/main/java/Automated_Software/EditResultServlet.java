package Automated_Software;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/EditResultServlet")
public class EditResultServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int resultId = Integer.parseInt(request.getParameter("result_id"));
        int obtainedMarks = Integer.parseInt(request.getParameter("obtained_marks"));

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement psGet = con.prepareStatement(
                "SELECT max_marks FROM results WHERE result_id=?");
            psGet.setInt(1, resultId);
            var rs = psGet.executeQuery();
            rs.next();
            int maxMarks = rs.getInt("max_marks");
            rs.close();
            psGet.close();

            double percentage = (obtainedMarks * 100.0) / maxMarks;
            String grade, remark;

            if (percentage >= 90) { grade = "A+"; remark = "Excellent"; }
            else if (percentage >= 75) { grade = "A"; remark = "Very Good"; }
            else if (percentage >= 60) { grade = "B"; remark = "Good"; }
            else if (percentage >= 40) { grade = "C"; remark = "Pass"; }
            else { grade = "F"; remark = "Fail"; }

            PreparedStatement psUpdate = con.prepareStatement(
                "UPDATE results SET obtained_marks=?, percentage=?, grade=?, remark=? WHERE result_id=?");
            psUpdate.setInt(1, obtainedMarks);
            psUpdate.setDouble(2, percentage);
            psUpdate.setString(3, grade);
            psUpdate.setString(4, remark);
            psUpdate.setInt(5, resultId);
            psUpdate.executeUpdate();

            psUpdate.close();
        } catch (Exception e) { e.printStackTrace(); }

        response.sendRedirect("ViewResultsAdmin.jsp");
    }
}
