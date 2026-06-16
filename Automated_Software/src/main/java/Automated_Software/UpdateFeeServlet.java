package Automated_Software;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/UpdateFeeServlet")
public class UpdateFeeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int feeId = Integer.parseInt(request.getParameter("fee_id"));
            String course = request.getParameter("course");
            double totalFee = Double.parseDouble(request.getParameter("total_fee"));
            double paidAmount = Double.parseDouble(request.getParameter("paid_amount"));
            String paymentDate = request.getParameter("payment_date");

            double dueAmount = totalFee - paidAmount;

            String status;
            if (paidAmount == 0) status = "DUE";
            else if (paidAmount < totalFee) status = "PARTIAL";
            else status = "PAID";

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE fees SET course=?, total_fee=?, paid_amount=?, due_amount=?, status=?, payment_date=? WHERE fee_id=?"
            );

            ps.setString(1, course);
            ps.setDouble(2, totalFee);
            ps.setDouble(3, paidAmount);
            ps.setDouble(4, dueAmount);
            ps.setString(5, status);
            ps.setDate(6, java.sql.Date.valueOf(paymentDate));
            ps.setInt(7, feeId);

            ps.executeUpdate();

            ps.close();
            con.close();

            response.sendRedirect("viewFees.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error updating fee: " + e.getMessage());
        }
    }
}
