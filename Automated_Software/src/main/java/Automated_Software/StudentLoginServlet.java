package Automated_Software;

import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/StudentLoginServlet")
public class StudentLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String studentIdInput = request.getParameter("student_id"); // STU5 or 5
        String password = request.getParameter("password");

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            // 🔹 Remove "STU" if user types it
            studentIdInput = studentIdInput.toUpperCase().replace("STU", "").trim();
            int studentId = Integer.parseInt(studentIdInput);

            // 🔹 Get DB connection
            con = DBConnection.getConnection();

            ps = con.prepareStatement(
                "SELECT * FROM student_accounts WHERE student_id=? AND password=?"
            );

            ps.setInt(1, studentId);
            ps.setString(2, password);

            rs = ps.executeQuery();

            if (rs.next()) {
                HttpSession session = request.getSession();

                // Store student info in session
                session.setAttribute("student_id", studentId);
                session.setAttribute("student_name", rs.getString("name"));
                session.setAttribute("student_course", rs.getString("course"));

                response.sendRedirect("studentDashboard.jsp");
            } else {
                response.setContentType("text/html");
                response.getWriter().println(
                    "<h3 style='color:red;text-align:center;'>Invalid Student ID or Password</h3>"
                );
                response.getWriter().println(
                    "<div style='text-align:center;'><a href='studentLogin.jsp'>Try Again</a></div>"
                );
            }

        } catch (NumberFormatException e) {
            response.getWriter().println(
                "<h3 style='color:red;text-align:center;'>Invalid Student ID Format (Use STU number)</h3>"
            );
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
            try { if (con != null) con.close(); } catch (Exception ignored) {}
        }
    }
}
