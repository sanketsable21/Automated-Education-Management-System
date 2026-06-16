<%@ page import="java.sql.*" %>
<%@ page import="Automated_Software.DBConnection" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
Integer studentId = (Integer) session.getAttribute("student_id");
String studentName = (String) session.getAttribute("student_name");

if(studentId == null){
    response.sendRedirect("studentLogin.jsp");
    return;
}

if(studentName == null){
    studentName = "Student";
}
%>

<!DOCTYPE html>
<html>
<head>
<title>My Results</title>

<style>
body {
    font-family: "Segoe UI", sans-serif;
    background:#f4f6f9;
    margin:0;
}

.container {
    width:90%;
    max-width:1000px;
    margin:40px auto;
    background:white;
    padding:25px;
    border-radius:10px;
    box-shadow:0 8px 20px rgba(0,0,0,0.1);
}

h2 {
    text-align:center;
    margin-bottom:10px;
}

.back-btn {
    display:inline-block;
    margin-bottom:15px;
    padding:8px 16px;
    background:#6c757d;
    color:white;
    text-decoration:none;
    border-radius:6px;
    font-size:14px;
    transition:0.3s;
}
.back-btn:hover {
    background:#5a6268;
}

table {
    width:100%;
    border-collapse:collapse;
}

th {
    background:#4e73df;
    color:white;
    padding:10px;
}

td {
    padding:10px;
    text-align:center;
    border-bottom:1px solid #ddd;
}

tr:nth-child(even){
    background:#f9f9f9;
}

.no-data {
    text-align:center;
    padding:20px;
    color:#888;
    font-style:italic;
}
</style>
</head>
<body>

<div class="container">

<h2>Welcome, <%= studentName %> — Your Results</h2>

<a href="studentDashboard.jsp" class="back-btn">⬅ Back to Dashboard</a>

<table>
<tr>
<th>Subject</th>
<th>Exam</th>
<th>Marks</th>
<th>Max Marks</th>
<th>Percentage</th>
<th>Grade</th>
<th>Remark</th>
</tr>

<%
Connection con = null;
PreparedStatement ps = null;
ResultSet rs = null;
boolean hasData = false;

try{
    con = DBConnection.getConnection();
    ps = con.prepareStatement(
        "SELECT sub.subject_name, r.exam_type, r.obtained_marks, r.max_marks, r.percentage, r.grade, r.remark " +
        "FROM results r JOIN subjects sub ON r.subject_id=sub.subject_id WHERE r.student_id=?"
    );

    ps.setInt(1, studentId);
    rs = ps.executeQuery();

    while(rs.next()){
        hasData = true;
%>
<tr>
<td><%=rs.getString("subject_name")%></td>
<td><%=rs.getString("exam_type")%></td>
<td><%=rs.getInt("obtained_marks")%></td>
<td><%=rs.getInt("max_marks")%></td>
<td><%=String.format("%.2f", rs.getDouble("percentage"))%>%</td>
<td><%=rs.getString("grade")%></td>
<td><%=rs.getString("remark")%></td>
</tr>
<%
    }

    if(!hasData){
%>
<tr>
<td colspan="7" class="no-data">No results available yet.</td>
</tr>
<%
    }

}catch(Exception e){
%>
<tr>
<td colspan="7" class="no-data">Error loading results.</td>
</tr>
<%
}finally{
    if(rs!=null) rs.close();
    if(ps!=null) ps.close();
    if(con!=null) con.close();
}
%>

</table>
</div>

</body>
</html>
