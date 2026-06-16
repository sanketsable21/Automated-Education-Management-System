package Automated_Software;

import java.io.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/EditStaffServlet2")
public class EditStaffServlet2 extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        int staffID = Integer.parseInt(req.getParameter("staffID"));
        String name = req.getParameter("name");
        String department = req.getParameter("department");
        String designation = req.getParameter("designation");
        String email = req.getParameter("email");
        String mobile = req.getParameter("mobile");

        Staff s = new Staff();
        s.setStaffID(staffID);
        s.setName(name);
        s.setDepartment(department);
        s.setDesignation(designation);
        s.setEmail(email);
        s.setMobile(mobile);

        int status = StaffDao.updateStaff(s);

        if (status > 0) {
            resp.sendRedirect("ViewStaffServlet");
        } else {
            out.println("<h3 style='color:red;text-align:center;'>❌ Unable to update staff.</h3>");
        }
    }
}
