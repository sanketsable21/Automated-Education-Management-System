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
<title>Add Student Results</title>

<style>
body {
    margin: 0;
    font-family: 'Segoe UI', sans-serif;
    background: linear-gradient(135deg, #eef2f7, #d9e4f5);
}

.container {
    width: 95%;
    max-width: 1000px;
    margin: 40px auto;
    background: #ffffff;
    padding: 30px;
    border-radius: 12px;
    box-shadow: 0 10px 25px rgba(0,0,0,0.1);
}

h2 {
    text-align: center;
    color: #2c3e50;
    margin-bottom: 20px;
}

h3 {
    text-align:center;
    color:#4e73df;
    margin-bottom: 20px;
}

select, input[type="number"] {
    padding: 8px;
    border-radius: 6px;
    border: 1px solid #ccc;
}

button {
    background: #4e73df;
    color: white;
    border: none;
    padding: 10px 18px;
    border-radius: 6px;
    cursor: pointer;
    font-size: 14px;
    transition: 0.3s;
}

button:hover { background: #2e59d9; }

table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 20px;
}

th {
    background: linear-gradient(45deg, #4e73df, #224abe);
    color: white;
    padding: 12px;
    text-transform: uppercase;
    font-size: 13px;
}

td {
    padding: 10px;
    text-align: center;
    border-bottom: 1px solid #ddd;
}

tr:nth-child(even) { background: #f9f9f9; }

.msg {
    text-align:center;
    font-weight:bold;
    margin-bottom:15px;
    color:green;
}

.back-btn {
    display:inline-block;
    margin-top:20px;
    padding:10px 18px;
    background:#2c3e50;
    color:white;
    text-decoration:none;
    border-radius:6px;
}
.back-btn:hover { background:#1a252f; }
</style>
</head>

<body>
<div class="container">

<h2>📝 Add Student Results</h2>

<%
String msg = request.getParameter("msg");
if(msg != null){
%>
<p class="msg"><%=msg%></p>
<% } %>

<%-- STEP 1: SELECT COURSE --%>
<% if(course == null){ %>

<form method="get" action="AddResults.jsp">
    <label>Select Course:</label>
    <select name="course" required>
        <option value="">--Select--</option>
        <option value="BSc CS">BSc CS</option>
        <option value="IT">IT</option>
        <option value="CSE">CSE</option>
    </select>
    <br><br>
    <button type="submit">Next</button>
    <a href="ViewResultsAdmin.jsp" class="back-btn">View Results</a>
    <a href="index.html" class="back-btn">⬅ Back</a>
  
  
 
</form>

<% }
else if(subjectIdStr == null){

    Connection con = DBConnection.getConnection();
    PreparedStatement ps = con.prepareStatement(
        "SELECT subject_id, subject_name FROM subjects WHERE course=?");
    ps.setString(1, course);
    ResultSet rs = ps.executeQuery();
%>

<form method="get" action="AddResults.jsp">
    <input type="hidden" name="course" value="<%=course%>">

    <label>Select Subject:</label>
    <select name="subject_id" required>
        <option value="">--Select Subject--</option>
        <% while(rs.next()){ %>
            <option value="<%=rs.getInt("subject_id")%>">
                <%=rs.getString("subject_name")%>
            </option>
        <% } %>
    </select>

    <br><br>
    <button type="submit">Load Students</button>
</form>

<%
    rs.close();
    ps.close();
    con.close();
}
else {

    int subjectId = Integer.parseInt(subjectIdStr);
    Connection con = DBConnection.getConnection();

    PreparedStatement psSub = con.prepareStatement(
        "SELECT subject_name FROM subjects WHERE subject_id=?");
    psSub.setInt(1, subjectId);
    ResultSet rsSub = psSub.executeQuery();
    String subjectName = "";
    if(rsSub.next()) subjectName = rsSub.getString("subject_name");
    rsSub.close();
    psSub.close();

    PreparedStatement ps = con.prepareStatement(
        "SELECT student_id, name FROM student_accounts WHERE course=?");
    ps.setString(1, course);
    ResultSet rs = ps.executeQuery();
%>

<h3>Course: <%=course%> | Subject: <%=subjectName%></h3>

<form action="SaveResultServlet" method="post">

    <input type="hidden" name="subject_id" value="<%=subjectId%>">

    <label>Exam Type:</label>
    <select name="exam_type" required>
        <option value="Midterm">Midterm</option>
        <option value="Final">Final</option>
        <option value="Practical">Practical</option>
    </select>

    &nbsp;&nbsp;

    <label>Max Marks:</label>
    <input type="number" name="max_marks" min="1" required>

    <table>
        <tr>
            <th>Student Name</th>
            <th>Obtained Marks</th>
        </tr>

        <% while(rs.next()){ %>
        <tr>
            <td>
                <%=rs.getString("name")%>
                <input type="hidden" name="student_id" value="<%=rs.getInt("student_id")%>">
            </td>
            <td>
                <input type="number" name="obtained_marks" min="0" required>
            </td>
        </tr>
        <% } %>
    </table>

    <br>
    <button type="submit">💾 Save Results</button>
</form>

<a href="AddResults.jsp" class="back-btn">⬅ Back to Dashboard</a>


<%
    rs.close();
    ps.close();
    con.close();
}
%>

</div>
</body>
</html>
