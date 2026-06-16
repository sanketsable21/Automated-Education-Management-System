package Automated_Software;

import java.io.*;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewStaffServlet")
public class ViewStaffServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        List<Staff> list = StaffDao.getAllStaff();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>View Staff | AutoSoft</title>");
        out.println("<style>");
        out.println("""
            body {
                font-family: 'Poppins', sans-serif;
                background: linear-gradient(135deg, #74ebd5, #ACB6E5);
                margin: 0;
                padding: 0;
                min-height: 100vh;
                overflow-x: hidden;
            }

            .container {
                max-width: 1200px;
                margin: 50px auto;
                background: white;
                border-radius: 20px;
                box-shadow: 0 8px 30px rgba(0,0,0,0.15);
                padding: 30px 40px;
                animation: fadeIn 0.7s ease-in-out;
            }

            @keyframes fadeIn {
                from { opacity: 0; transform: translateY(15px); }
                to { opacity: 1; transform: translateY(0); }
            }

            h2 {
                text-align: center;
                color: #333;
                margin-bottom: 25px;
                font-size: 28px;
            }

            .search-bar {
                text-align: center;
                margin-bottom: 25px;
            }

            .search-bar input {
                width: 60%;
                padding: 10px 15px;
                border-radius: 25px;
                border: 1px solid #ccc;
                outline: none;
                font-size: 16px;
                transition: 0.3s;
            }

            .search-bar input:focus {
                border-color: #007bff;
                box-shadow: 0 0 5px rgba(0,123,255,0.5);
            }

            table {
                width: 100%;
                border-collapse: collapse;
                text-align: center;
                font-size: 15px;
                margin-top: 10px;
                border-radius: 10px;
                overflow: hidden;
            }

            th, td {
                padding: 12px 15px;
                border-bottom: 1px solid #ddd;
            }

            th {
                background: #007bff;
                color: white;
                position: sticky;
                top: 0;
                z-index: 1;
            }

            tr:hover {
                background: #f3f9ff;
                transition: 0.3s;
            }

            a {
                text-decoration: none;
                color: #007bff;
                font-weight: bold;
            }

            a:hover {
                color: #0056b3;
            }

            .add-btn {
                display: inline-block;
                background: #007bff;
                color: white;
                padding: 10px 20px;
                border-radius: 25px;
                text-decoration: none;
                margin-bottom: 15px;
                transition: 0.3s;
            }

            .add-btn:hover {
                background: #0056b3;
            }

            .no-data {
                text-align: center;
                color: #888;
                font-size: 18px;
                padding: 20px;
            }
        """);
        out.println("</style>");

        // Live search script using AJAX
        out.println("""
            <script>
                function searchStaff() {
                    const query = document.getElementById('searchInput').value;
                    const xhr = new XMLHttpRequest();
                    xhr.open('GET', 'SearchStaffServlet?query=' + query, true);
                    xhr.onload = function() {
                        if (xhr.status === 200) {
                            document.getElementById('tableContainer').innerHTML = xhr.responseText;
                        }
                    };
                    xhr.send();
                }
            </script>
        """);

        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>👩‍🏫 Staff Directory</h2>");
        out.println("<div class='search-bar'>");
        out.println("<input type='text' id='searchInput' placeholder='🔍 Search staff by name, department, or email...' onkeyup='searchStaff()'>");
        out.println("</div>");
        out.println("<a href='staff.html' class='add-btn'>➕ Add New Staff</a>");
        out.println("<div id='tableContainer'>");

        if (list == null || list.isEmpty()) {
            out.println("<div class='no-data'>No staff records found.</div>");
        } else {
            out.println("<table>");
            out.println("<tr><th>Staff ID</th><th>Name</th><th>Department</th><th>Designation</th><th>Email</th><th>Mobile</th><th>Edit</th><th>Delete</th></tr>");
            for (Staff s : list) {
                out.println("<tr>");
                out.println("<td>" + s.getStaffID() + "</td>");
                out.println("<td>" + s.getName() + "</td>");
                out.println("<td>" + s.getDepartment() + "</td>");
                out.println("<td>" + s.getDesignation() + "</td>");
                out.println("<td>" + s.getEmail() + "</td>");
                out.println("<td>" + s.getMobile() + "</td>");
                out.println("<td><a href='EditStaffServlet?staffID=" + s.getStaffID() + "'>✏️</a></td>");
                out.println("<td><a href='DeleteStaffServlet?staffID=" + s.getStaffID() + "' onclick=\"return confirm('Are you sure you want to delete this staff member?');\">🗑️</a></td>");
                out.println("</tr>");
            }
            out.println("</table>");
        }

        out.println("</div>"); // tableContainer
        out.println("</div>"); // container
        out.println("</body>");
        out.println("</html>");
    }
}
