package Automated_Software;

import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/EditServlet2")
public class EditServlet2 extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String department = request.getParameter("department");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        Students s = new Students();
        s.setId(id);
        s.setName(name);
        s.setDepartment(department);
        s.setEmail(email);
        s.setMobile(mobile);

        StudentsDao.update(s);
        response.sendRedirect("ViewServlet");
    }
}
