package Automated_Software;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DeleteFeeServlet")
public class DeleteFeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int feeId = Integer.parseInt(request.getParameter("fee_id"));

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM fees WHERE fee_id=?")) {

            ps.setInt(1, feeId);
            ps.executeUpdate();
            response.sendRedirect("viewFees.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
