<%@ page import="java.sql.*" %>
<%@ page import="Automated_Software.DBConnection" %>

<!DOCTYPE html>
<html>
<head>
<title>Manage Student Results</title>
<style>
body { 
    font-family: Segoe UI; 
    background:#f4f6f9; 
    margin:0; 
}

.container { 
    width:95%; 
    max-width:1100px; 
    margin:40px auto; 
    background:white; 
    padding:25px; 
    border-radius:10px; 
    box-shadow:0 8px 20px rgba(0,0,0,0.1);
    position: relative;
}

h2 { 
    text-align:center; 
    margin-bottom:20px; 
}

/* 🔙 Back Button Style */
.back-btn {
    position: absolute;
    left: 25px;
    top: 25px;
    padding: 8px 16px;
    background: linear-gradient(135deg, #6c757d, #5a6268);
    color: white;
    text-decoration: none;
    border-radius: 6px;
    font-size: 14px;
    font-weight: 500;
    transition: all 0.3s ease;
    box-shadow: 0 4px 10px rgba(0,0,0,0.1);
}

.back-btn:hover {
    background: linear-gradient(135deg, #5a6268, #495057);
    transform: translateY(-2px);
    box-shadow: 0 6px 14px rgba(0,0,0,0.15);
}

.back-btn:active {
    transform: translateY(0);
    box-shadow: 0 3px 8px rgba(0,0,0,0.1);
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

.btn { 
    padding:6px 12px; 
    border:none; 
    border-radius:5px; 
    color:white; 
    cursor:pointer; 
}

.edit { background:#1cc88a; }
.delete { background:#e74a3b; }
</style>
</head>
<body>

<div class="container">

    <!-- 🔙 Back Button -->
    <a href="AddResults.jsp" class="back-btn">⬅ Back</a>

    <h2>📊 Manage Student Results</h2>

<table>
<tr>
<th>Student</th>
<th>Subject</th>
<th>Exam</th>
<th>Marks</th>
<th>Max</th>
<th>Percentage</th>
<th>Grade</th>
<th>Remark</th>
<th>Action</th>
</tr>

<%
Connection con = DBConnection.getConnection();
PreparedStatement ps = con.prepareStatement(
"SELECT r.result_id, s.name, sub.subject_name, r.exam_type, r.obtained_marks, r.max_marks, r.percentage, r.grade, r.remark " +
"FROM results r " +
"JOIN student_accounts s ON r.student_id = s.student_id " +
"JOIN subjects sub ON r.subject_id = sub.subject_id");

ResultSet rs = ps.executeQuery();

while(rs.next()){
%>
<tr>
<td><%=rs.getString(2)%></td>
<td><%=rs.getString(3)%></td>
<td><%=rs.getString(4)%></td>
<td><%=rs.getInt(5)%></td>
<td><%=rs.getInt(6)%></td>
<td><%=rs.getDouble(7)%>%</td>
<td><%=rs.getString(8)%></td>
<td><%=rs.getString(9)%></td>
<td>
    <form action="EditResultServlet" method="post" style="display:inline;">
        <input type="hidden" name="result_id" value="<%=rs.getInt(1)%>">
        <input type="number" name="obtained_marks" placeholder="New Marks" required style="width:90px;">
        <button class="btn edit">Update</button>
    </form>

    <form action="DeleteResultServlet" method="post" style="display:inline;">
        <input type="hidden" name="result_id" value="<%=rs.getInt(1)%>">
        <button class="btn delete" onclick="return confirm('Delete this result?')">Delete</button>
    </form>
</td>
</tr>
<% }
rs.close(); ps.close(); con.close(); %>

</table>
</div>

</body>
</html>
