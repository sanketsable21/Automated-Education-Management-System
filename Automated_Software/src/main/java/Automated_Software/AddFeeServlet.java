package Automated_Software;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AddFeeServlet")
public class AddFeeServlet extends HttpServlet {
 protected void doPost(HttpServletRequest request, HttpServletResponse response)
 throws ServletException, IOException {

  int studentId = Integer.parseInt(request.getParameter("studentId"));
  String course = request.getParameter("course");
  double totalFee = Double.parseDouble(request.getParameter("total_fee"));
  double paidAmount = Double.parseDouble(request.getParameter("paid_amount"));
  double dueAmount = totalFee - paidAmount;
  String paymentDate = request.getParameter("payment_date");

  String status = (paidAmount == 0) ? "DUE" :
                  (paidAmount < totalFee) ? "PARTIAL" : "PAID";

  try (Connection con = DBConnection.getConnection();
       PreparedStatement ps = con.prepareStatement(
        "INSERT INTO fees(student_id,course,total_fee,paid_amount,due_amount,status,payment_date) VALUES (?,?,?,?,?,?,?)")) {

    ps.setInt(1, studentId);
    ps.setString(2, course);
    ps.setDouble(3, totalFee);
    ps.setDouble(4, paidAmount);
    ps.setDouble(5, dueAmount);
    ps.setString(6, status);
    ps.setDate(7, java.sql.Date.valueOf(paymentDate));

    ps.executeUpdate();
    response.sendRedirect("viewFees.jsp");
  } catch(Exception e){
    e.printStackTrace();
  }
 }
}
