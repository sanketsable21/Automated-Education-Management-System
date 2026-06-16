package Automated_Software;

import java.io.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DeleteStaffServlet")
public class DeleteStaffServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int staffID = Integer.parseInt(req.getParameter("staffID"));
        int status = StaffDao.deleteStaff(staffID);

        if (status > 0) {
            resp.sendRedirect("ViewStaffServlet");
        } else {
            resp.getWriter().println("<h3 style='color:red;text-align:center;'>❌ Unable to delete staff.</h3>");
        }
    }
}
