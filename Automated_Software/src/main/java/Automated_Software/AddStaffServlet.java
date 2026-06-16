package Automated_Software;

import java.io.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AddStaffServlet")
public class AddStaffServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        Staff s = new Staff();
        s.setName(req.getParameter("name"));
        s.setDepartment(req.getParameter("department"));
        s.setDesignation(req.getParameter("designation"));
        s.setEmail(req.getParameter("email"));
        s.setMobile(req.getParameter("mobile"));

        int status = StaffDao.save(s);

        if (status > 0) {
            out.println("<script>alert('Staff added successfully!'); window.location='ViewStaffServlet';</script>");
        } else {
            out.println("<script>alert('Error adding staff. Try again.'); window.location='staff.html';</script>");
        }
    }
}
