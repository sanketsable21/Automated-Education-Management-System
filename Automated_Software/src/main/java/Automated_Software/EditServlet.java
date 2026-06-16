package Automated_Software;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/EditServlet")
public class EditServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String sid = request.getParameter("id");
        int id = Integer.parseInt(sid);

        Students s = StudentsDao.getStudentsById(id);

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Edit Student</title>");
        out.println("<style>");
        out.println("body {font-family:'Poppins',sans-serif;background:linear-gradient(135deg,#84fab0,#8fd3f4);margin:0;padding:0;display:flex;justify-content:center;align-items:center;height:100vh;}");
        out.println(".edit-container {background:white;border-radius:20px;box-shadow:0 10px 30px rgba(0,0,0,0.1);padding:40px;width:400px;animation:slideIn 0.8s ease;}");
        out.println("h2 {text-align:center;color:#004aad;margin-bottom:25px;}");
        out.println("label {font-weight:600;display:block;margin:10px 0 5px;color:#333;}");
        out.println("input[type='text'], input[type='email'] {width:100%;padding:10px;border:1px solid #ccc;border-radius:8px;font-size:15px;transition:0.3s;}");
        out.println("input:focus {border-color:#00b4d8;outline:none;box-shadow:0 0 8px rgba(0,180,216,0.4);}");
        out.println(".form-buttons {display:flex;justify-content:space-between;margin-top:20px;}");
        out.println(".btn {border:none;padding:10px 20px;border-radius:8px;color:white;font-size:16px;cursor:pointer;transition:0.3s;}");
        out.println(".btn-update {background:linear-gradient(90deg,#4facfe,#00f2fe);}");
        out.println(".btn-update:hover {transform:scale(1.05);background:linear-gradient(90deg,#00f2fe,#4facfe);}");
        out.println(".btn-back {background:#ff6b6b;}");
        out.println(".btn-back:hover {transform:scale(1.05);background:#ff4c4c;}");
        out.println("@keyframes slideIn {from {transform:translateY(-50px);opacity:0;} to {transform:translateY(0);opacity:1;}}");
        out.println("a.home-link {display:block;text-align:center;margin-top:20px;color:#004aad;text-decoration:none;font-weight:bold;}");
        out.println("a.home-link:hover {text-decoration:underline;}");
        out.println("</style></head><body>");

        out.println("<div class='edit-container'>");
        out.println("<h2>✏️ Edit Student</h2>");
        out.println("<form action='EditServlet2' method='post'>");

        out.println("<input type='hidden' name='id' value='" + s.getId() + "'/>");

        out.println("<label>Name:</label>");
        out.println("<input type='text' name='name' value='" + s.getName() + "' required>");

        out.println("<label>Department:</label>");
        out.println("<input type='text' name='department' value='" + s.getDepartment() + "' required>");

        out.println("<label>Email:</label>");
        out.println("<input type='email' name='email' value='" + s.getEmail() + "' required>");

        out.println("<label>Mobile:</label>");
        out.println("<input type='text' name='mobile' value='" + s.getMobile() + "' required>");

        out.println("<div class='form-buttons'>");
        out.println("<button type='submit' class='btn btn-update'>💾 Update</button>");
        out.println("<button type='button' class='btn btn-back' onclick=\"window.location.href='ViewServlet'\">⬅ Back</button>");
        out.println("</div>");
        out.println("</form>");
        out.println("<a class='home-link' href='index.html'>🏠 Go to Home</a>");
        out.println("</div>");
        out.println("</body></html>");
    }
}
