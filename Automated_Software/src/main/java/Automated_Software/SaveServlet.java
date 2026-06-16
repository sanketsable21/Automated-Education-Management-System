package Automated_Software;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        // ✅ Get parameters
        String name = req.getParameter("name");
        String department = req.getParameter("department");
        String email = req.getParameter("email");
        String mobile = req.getParameter("mobile");

        // ✅ Generate student_id automatically (varchar)
        String studentId = "STU" + System.currentTimeMillis();

        // ✅ Create student object
        Students s = new Students();
        s.setStudentID(studentId);
        s.setName(name);
        s.setDepartment(department);
        s.setEmail(email);
        s.setMobile(mobile);

        // ✅ Save to DB
        int status = StudentsDao.save(s);

        if (status > 0) {
            showSuccessPage(out, s);
        } else {
            showErrorPage(out, "❌ Failed to save student! Please try again.");
        }
    }

    private void showSuccessPage(PrintWriter out, Students s) {
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Student Saved</title>");
        out.println("<style>");
        out.println("body {"
                + "font-family: 'Poppins', sans-serif;"
                + "background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);"
                + "height: 100vh;"
                + "display: flex;"
                + "flex-direction: column;"
                + "justify-content: center;"
                + "align-items: center;"
                + "margin: 0;"
                + "overflow: hidden;"
                + "animation: fadeIn 1s ease-in-out;"
                + "}");

        out.println("@keyframes fadeIn {"
                + "from {opacity: 0; transform: translateY(20px);}"
                + "to {opacity: 1; transform: translateY(0);}"
                + "}");

        out.println(".success-box {"
                + "background: white;"
                + "padding: 40px 60px;"
                + "border-radius: 20px;"
                + "box-shadow: 0 8px 20px rgba(0,0,0,0.2);"
                + "text-align: center;"
                + "animation: slideUp 0.8s ease-in-out;"
                + "}");

        out.println("@keyframes slideUp {"
                + "from {transform: translateY(40px); opacity: 0;}"
                + "to {transform: translateY(0); opacity: 1;}"
                + "}");

        out.println(".checkmark {"
                + "font-size: 60px;"
                + "color: #28a745;"
                + "animation: pulse 1.5s infinite;"
                + "}");

        out.println("@keyframes pulse {"
                + "0% {transform: scale(1); opacity: 1;}"
                + "50% {transform: scale(1.1); opacity: 0.8;}"
                + "100% {transform: scale(1); opacity: 1;}"
                + "}");

        out.println("h2 { color: #333; margin-bottom: 15px; }");
        out.println("p { color: #555; font-size: 1.1em; line-height: 1.6; }");

        out.println("a {"
                + "display: inline-block;"
                + "margin: 15px 10px;"
                + "text-decoration: none;"
                + "color: white;"
                + "background: #007bff;"
                + "padding: 10px 20px;"
                + "border-radius: 8px;"
                + "font-weight: 500;"
                + "transition: 0.3s;"
                + "}");

        out.println("a:hover { background: #0056b3; transform: scale(1.05); }");

        out.println("</style></head><body>");

        out.println("<div class='success-box'>");
        out.println("<div class='checkmark'>✅</div>");
        out.println("<h2>Student Saved Successfully!</h2>");
        out.println("<p><b>Student ID:</b> " + s.getStudentID() + "<br>");
        out.println("<b>Name:</b> " + s.getName() + "<br>");
        out.println("<b>Department:</b> " + s.getDepartment() + "<br>");
        out.println("<b>Email:</b> " + s.getEmail() + "<br>");
        out.println("<b>Mobile:</b> " + s.getMobile() + "</p>");
        out.println("<a href='index.html'>🏠 Home</a>");
        out.println("<a href='ViewServlet'>📋 View All Students</a>");
        out.println("</div>");

        out.println("</body></html>");
    }


    private void showErrorPage(PrintWriter out, String message) {
        out.println("<html><body style='font-family:Poppins;text-align:center;padding-top:100px;color:red;'>");
        out.println("<h2>" + message + "</h2>");
        out.println("<a href='index.html'>⬅ Go Back</a>");
        out.println("</body></html>");
    }
}
