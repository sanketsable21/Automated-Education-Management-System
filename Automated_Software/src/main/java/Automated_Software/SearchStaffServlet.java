package Automated_Software;

import java.io.*;
import java.util.List;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/SearchStaffServlet")
public class SearchStaffServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String query = req.getParameter("query");
        if (query == null || query.trim().isEmpty()) {
            out.println("<p style='text-align:center;'>Please enter a search term.</p>");
            return;
        }

        List<Staff> list = StaffDao.searchStaff(query);

        if (list.isEmpty()) {
            out.println("<p style='text-align:center;'>No staff found for <b>" + query + "</b>.</p>");
            return;
        }

        out.println("<table border='1' width='100%' style='border-collapse:collapse;'>");
        out.println("<tr><th>Staff ID</th><th>Name</th><th>Department</th><th>Designation</th><th>Email</th><th>Mobile</th><th>Edit</th><th>Delete</th></tr>");

        for (Staff s : list) {
            out.println("<tr>");
            out.println("<td>" + s.getStaffID() + "</td>");
            out.println("<td>" + s.getName() + "</td>");
            out.println("<td>" + s.getDepartment() + "</td>");
            out.println("<td>" + s.getDesignation() + "</td>");
            out.println("<td>" + s.getEmail() + "</td>");
            out.println("<td>" + s.getMobile() + "</td>");
            out.println("<td><a href='EditStaffServlet?staffID=" + s.getStaffID() + "'>✏️ Edit</a></td>");
            out.println("<td><a href='DeleteStaffServlet?staffID=" + s.getStaffID() + "' onclick=\"return confirm('Delete this staff?');\">🗑️ Delete</a></td>");
            out.println("</tr>");
        }

        out.println("</table>");
    }
}
