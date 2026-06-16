package Automated_Software;

import java.io.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/EditStaffServlet")
public class EditStaffServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        int staffID = Integer.parseInt(req.getParameter("staffID"));
        Staff s = StaffDao.getStaffById(staffID);

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Edit Staff | AutoSoft</title>");
        out.println("<style>");
        out.println("body{font-family:Poppins,sans-serif;background:linear-gradient(135deg,#74ebd5,#ACB6E5);padding:40px;margin:0;} "
                  + ".form-container{max-width:600px;margin:0 auto;background:#fff;padding:30px;border-radius:15px;"
                  + "box-shadow:0 8px 25px rgba(0,0,0,0.15);} "
                  + "h2{text-align:center;margin-bottom:25px;color:#333;} "
                  + "label{display:block;margin-top:15px;color:#555;font-weight:600;} "
                  + "input{width:100%;padding:10px;border:1px solid #ccc;border-radius:8px;margin-top:6px;font-size:15px;} "
                  + ".btn{display:block;width:100%;margin-top:25px;padding:12px;background:#007bff;color:white;border:none;border-radius:8px;font-size:16px;cursor:pointer;} "
                  + ".btn:hover{background:#0056b3;}");
        out.println("</style></head><body>");
        out.println("<div class='form-container'>");
        out.println("<h2>✏️ Edit Staff</h2>");
        out.println("<form action='EditStaffServlet2' method='post'>");
        out.println("<input type='hidden' name='staffID' value='" + s.getStaffID() + "'/>");
        out.println("<label>Name:</label><input type='text' name='name' value='" + s.getName() + "' required>");
        out.println("<label>Department:</label><input type='text' name='department' value='" + s.getDepartment() + "' required>");
        out.println("<label>Designation:</label><input type='text' name='designation' value='" + s.getDesignation() + "' required>");
        out.println("<label>Email:</label><input type='email' name='email' value='" + s.getEmail() + "' required>");
        out.println("<label>Mobile:</label><input type='text' name='mobile' value='" + s.getMobile() + "' required>");
        out.println("<input type='submit' class='btn' value='💾 Update Staff'>");
        out.println("</form></div></body></html>");
    }
}
