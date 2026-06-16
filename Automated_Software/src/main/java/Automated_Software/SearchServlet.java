package Automated_Software;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String query = req.getParameter("query");
        List<Students> list;

        if (query != null && !query.trim().isEmpty()) {
            list = StudentsDao.searchStudents(query);
        } else {
            list = StudentsDao.getAllStudents();
        }

        out.println("<table>");
        out.println("<tr>"
                + "<th>ID</th>"
                + "<th>Student ID</th>"
                + "<th>Name</th>"
                + "<th>Department</th>"
                + "<th>Email</th>"
                + "<th>Mobile</th>"
                + "<th>Edit</th>"
                + "<th>Delete</th>"
                + "</tr>");

        if (list.isEmpty()) {
            out.println("<tr><td colspan='8' style='text-align:center;'>No records found</td></tr>");
        } else {
            for (Students s : list) {
                out.println("<tr>"
                        + "<td>" + s.getId() + "</td>"
                        + "<td>" + (s.getStudentID() == null ? "" : s.getStudentID()) + "</td>"
                        + "<td>" + s.getName() + "</td>"
                        + "<td>" + s.getDepartment() + "</td>"
                        + "<td>" + s.getEmail() + "</td>"
                        + "<td>" + s.getMobile() + "</td>"
                        + "<td class='actions'><a href='EditServlet?id=" + s.getId() + "'>✏️ Edit</a></td>"
                        + "<td class='actions'><a href='DeleteServlet?id=" + s.getId() + "' onclick=\"return confirm('Delete this student?');\">🗑️ Delete</a></td>"
                        + "</tr>");
            }
        }
        out.println("</table>");
    }
}
