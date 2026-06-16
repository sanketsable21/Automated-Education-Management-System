package Automated_Software;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DeleteResultServlet")
public class DeleteResultServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int resultId = Integer.parseInt(request.getParameter("result_id"));

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM results WHERE result_id=?");
            ps.setInt(1, resultId);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) { e.printStackTrace(); }

        response.sendRedirect("ViewResultsAdmin.jsp");
    }
}
