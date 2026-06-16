package Automated_Software;

import java.io.*;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>View Students</title>");
        out.println("<style>");
        out.println("body {font-family:'Poppins',sans-serif;background:linear-gradient(135deg,#74ebd5,#ACB6E5);margin:0;padding:40px;color:#333;}");
        out.println("h2 {text-align:center;color:#006aad;}");
        out.println("table {width:90%;margin:20px auto;border-collapse:collapse;background:white;border-radius:10px;overflow:hidden;box-shadow:0 0 15px rgba(0,0,0,0.1);}");
        out.println("th,td {padding:12px 15px;text-align:center;border-bottom:1px solid #ddd;}");
        out.println("th {background:#004aad;color:white;}");
        out.println("tr:hover {background:#f1f1f1;}");
        out.println("a.btn {padding:6px 12px;border-radius:6px;text-decoration:none;color:white;font-weight:bold;}");
        out.println(".edit {background:#00b4d8;}");
        out.println(".delete {background:#ef233c;}");
        out.println(".home {display:block;text-align:center;margin-top:20px;color:#004aad;font-weight:bold;text-decoration:none;}");
        out.println("</style></head><body>");

        out.println("<h2>📋 Student Records</h2>");
        out.println("<table>");
        out.println("<tr><th>ID</th><th>Student ID</th><th>Name</th><th>Department</th><th>Email</th><th>Mobile</th><th>Edit</th><th>Delete</th></tr>");

        try (Connection con = StudentsDao.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getString("student_id") + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("department") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("mobile") + "</td>");
                out.println("<td><a href='EditServlet?id=" + rs.getInt("id") + "' class='btn edit'>✏️ Edit</a></td>");
                out.println("<td><a href='DeleteServlet?id=" + rs.getInt("id") + "' class='btn delete' onclick=\"return confirm('Delete this record?');\">🗑️ Delete</a></td>");
                out.println("</tr>");
            }

            if (!hasData) {
                out.println("<tr><td colspan='8' style='text-align:center;color:gray;'>No students found</td></tr>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
            out.println("<tr><td colspan='8' style='color:red;text-align:center;'>Error: " + e.getMessage() + "</td></tr>");
        }

        out.println("</table>");
        out.println("<a href='index.html' class='home'>🏠 Go Back to Home</a>");
        out.println("</body></html>");
    }
}
