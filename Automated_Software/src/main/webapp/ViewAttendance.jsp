<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="Automated_Software.DBConnection" %>

<%
    Integer studentId = (Integer) session.getAttribute("student_id");
    if(studentId == null){
        response.sendRedirect("studentLogin.jsp");
        return;
    }

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Attendance</title>

<style>
    body {
        margin: 0;
        font-family: 'Segoe UI', Tahoma, sans-serif;
        background: linear-gradient(135deg, #eef2f7, #d9e4f5);
    }

    /* Top Header Bar */
    .topbar {
        background: #2c3e50;
        color: white;
        padding: 15px 30px;
        font-size: 18px;
        font-weight: 600;
        display: flex;
        justify-content: space-between;
        align-items: center;
        box-shadow: 0 2px 8px rgba(0,0,0,0.1);
    }

    .topbar a {
        color: white;
        text-decoration: none;
        background: #1abc9c;
        padding: 8px 14px;
        border-radius: 6px;
        font-size: 14px;
        transition: 0.3s;
    }

    .topbar a:hover {
        background: #16a085;
    }

    .container {
        width: 90%;
        max-width: 1000px;
        margin: 40px auto;
    }

    .card {
        background: #ffffff;
        padding: 25px 30px;
        border-radius: 12px;
        box-shadow: 0 10px 25px rgba(0,0,0,0.08);
        animation: fadeIn 0.4s ease-in-out;
    }

    h2 {
        margin-top: 0;
        text-align: center;
        color: #2c3e50;
        margin-bottom: 20px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 15px;
        font-size: 14px;
    }

    th {
        background: #4e73df;
        color: white;
        padding: 12px;
    }

    td {
        padding: 10px;
        text-align: center;
        border-bottom: 1px solid #e3e6f0;
    }

    tr:nth-child(even) { background: #f8f9fc; }
    tr:hover { background: #eef2ff; }

    .good {
        color: #1cc88a;
        font-weight: bold;
    }

    .warning {
        color: #e74a3b;
        font-weight: bold;
    }

    .no-data {
        text-align: center;
        margin-top: 20px;
        color: #7f8c8d;
        font-size: 15px;
    }

    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(10px); }
        to { opacity: 1; transform: translateY(0); }
    }
</style>
</head>

<body>

<div class="topbar">
    <div>Student Portal • Attendance</div>
    <a href="studentDashboard.jsp">⬅ Back to Dashboard</a>
</div>

<div class="container">
    <div class="card">
        <h2>My Attendance Report</h2>

        <%
            try {
                con = DBConnection.getConnection();
                ps = con.prepareStatement(
                    "SELECT s.subject_name, " +
                    "COUNT(a.attendance_id) AS total_classes, " +
                    "SUM(CASE WHEN a.status='PRESENT' THEN 1 ELSE 0 END) AS presents, " +
                    "ROUND((SUM(CASE WHEN a.status='PRESENT' THEN 1 ELSE 0 END)/COUNT(a.attendance_id))*100,2) AS percentage " +
                    "FROM attendance a " +
                    "JOIN subjects s ON a.subject_id=s.subject_id " +
                    "WHERE a.student_id=? GROUP BY s.subject_name");

                ps.setInt(1, studentId);
                rs = ps.executeQuery();

                boolean hasData = false;
        %>

        <table>
            <tr>
                <th>Subject</th>
                <th>Total Classes</th>
                <th>Present</th>
                <th>Attendance %</th>
            </tr>

            <%
                while(rs.next()){
                    hasData = true;
                    double percent = rs.getDouble("percentage");
            %>
            <tr>
                <td><%=rs.getString("subject_name")%></td>
                <td><%=rs.getInt("total_classes")%></td>
                <td><%=rs.getInt("presents")%></td>
                <td class="<%= percent >= 75 ? "good" : "warning" %>">
                    <%=percent%>%
                </td>
            </tr>
            <% } %>
        </table>

        <% if(!hasData){ %>
            <div class="no-data">No attendance records found.</div>
        <% } %>

        <%
            } catch(Exception e){
                out.println("<div class='no-data'>Error loading attendance</div>");
            } finally {
                if(rs!=null) rs.close();
                if(ps!=null) ps.close();
                if(con!=null) con.close();
            }
        %>

    </div>
</div>

</body>
</html>
