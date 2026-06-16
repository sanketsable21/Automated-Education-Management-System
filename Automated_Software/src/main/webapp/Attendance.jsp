<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="Automated_Software.DBConnection" %>

<%
String course = request.getParameter("course");
String subjectIdStr = request.getParameter("subject_id");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Attendance</title>

<style>
    body {
        margin: 0;
        font-family: 'Segoe UI', sans-serif;
        background: linear-gradient(135deg, #eef2f7, #d9e4f5);
    }

    .container {
        width: 90%;
        max-width: 850px;
        margin: 50px auto;
        background: #ffffff;
        padding: 30px;
        border-radius: 12px;
        box-shadow: 0 10px 30px rgba(0,0,0,0.08);
        animation: fadeIn 0.5s ease-in-out;
    }

    h2 {
        text-align: center;
        color: #2c3e50;
        margin-bottom: 25px;
    }

    label {
        font-weight: 600;
        color: #34495e;
    }

    select, input[type="date"] {
        padding: 8px 10px;
        border-radius: 6px;
        border: 1px solid #ccc;
        width: 100%;
        max-width: 300px;
        margin-top: 5px;
    }

    button {
        background: #2c3e50;
        color: white;
        border: none;
        padding: 10px 18px;
        border-radius: 6px;
        cursor: pointer;
        font-size: 14px;
        transition: 0.3s;
    }

    button:hover {
        background: #1a252f;
        transform: scale(1.05);
    }

    .back-btn {
        background: #6c757d;
        margin-bottom: 15px;
    }

    .back-btn:hover {
        background: #545b62;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 20px;
    }

    th {
        background: #2c3e50;
        color: white;
        padding: 10px;
    }

    td {
        padding: 10px;
        text-align: center;
        border-bottom: 1px solid #ddd;
    }

    tr:nth-child(even) { background: #f9f9f9; }
    tr:hover { background: #eef5ff; }

    .form-group { margin-bottom: 15px; }

    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(10px); }
        to { opacity: 1; transform: translateY(0); }
    }
</style>
</head>

<body>
<div class="container">

<h2>Student Attendance Management</h2>

<%
/* ================= STEP 1: COURSE SELECTION ================= */
if(course == null){
%>

<button class="back-btn" onclick="history.back()">← Back</button>

<form method="get" action="Attendance.jsp">
    <div class="form-group">
        <label>Select Course:</label>
<select name="course" required>
    <option value="CSE">CSE</option>
    <option value="IT">IT</option>
    <option value="AIML">AIML</option>
</select>
        
    </div>
    <button type="submit">Next</button>
</form>

<%
}

/* ================= STEP 2: SUBJECT SELECTION ================= */
else if(subjectIdStr == null){

    Connection con = DBConnection.getConnection();
    PreparedStatement ps = con.prepareStatement(
        "SELECT subject_id, subject_name FROM subjects WHERE course=?");
    ps.setString(1, course);
    ResultSet rs = ps.executeQuery();
%>

<button class="back-btn" onclick="history.back()">← Back</button>

<form method="get" action="Attendance.jsp">
    <input type="hidden" name="course" value="<%=course%>">

    <div class="form-group">
        <label>Select Subject</label><br>
        <select name="subject_id" required>
            <option value="">-- Select Subject --</option>
            <% while(rs.next()){ %>
                <option value="<%=rs.getInt("subject_id")%>">
                    <%=rs.getString("subject_name")%>
                </option>
            <% } %>
        </select>
    </div>

    <button type="submit">Load Students</button>
</form>

<%
    rs.close();
    ps.close();
    con.close();
}

/* ================= STEP 3: STUDENT LIST ================= */
else{

    int subjectId = Integer.parseInt(subjectIdStr);

    Connection con = DBConnection.getConnection();
    PreparedStatement ps = con.prepareStatement(
        "SELECT student_id, name FROM student_accounts WHERE course=?");
    ps.setString(1, course);
    ResultSet rs = ps.executeQuery();
%>

<button class="back-btn" onclick="history.back()">← Back</button>

<form action="MarkAttendanceServlet" method="post">
    <input type="hidden" name="subject_id" value="<%=subjectId%>">
    <input type="hidden" name="course" value="<%=course%>">

    <div class="form-group">
        <label>Date</label><br>
        <input type="date" name="date" required>
    </div>

    <table>
        <tr>
            <th>Student Name</th>
            <th>Present</th>
        </tr>

        <% while(rs.next()){ %>
        <tr>
            <td><%=rs.getString("name")%></td>
            <td>
                <input type="checkbox" name="status_<%=rs.getInt("student_id")%>" value="PRESENT">
            </td>
        </tr>
        <% } %>
    </table>

    <br>
    <button type="submit">Save Attendance</button>
</form>

<%
    rs.close();
    ps.close();
    con.close();
}
%>

</div>
</body>
</html>
