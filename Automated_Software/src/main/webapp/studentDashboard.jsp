<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="Automated_Software.DBConnection" %>

<%
Integer studentId = (Integer) session.getAttribute("student_id");
if(studentId == null){
    response.sendRedirect("studentLogin.jsp");
    return;
}

String name="", course="";
double total=0, paid=0, due=0;
String status="";

Connection con=null;
PreparedStatement ps=null;
ResultSet rs=null;

try{
    con = DBConnection.getConnection();

    ps = con.prepareStatement("SELECT name,course FROM student_accounts WHERE student_id=?");
    ps.setInt(1, studentId);
    rs = ps.executeQuery();
    if(rs.next()){
        name = rs.getString("name");
        course = rs.getString("course");
    }
    rs.close(); ps.close();

    ps = con.prepareStatement("SELECT * FROM fees WHERE student_id=? ORDER BY payment_date DESC LIMIT 1");
    ps.setInt(1, studentId);
    rs = ps.executeQuery();
    if(rs.next()){
        total = rs.getDouble("total_fee");
        paid = rs.getDouble("paid_amount");
        due = rs.getDouble("due_amount");
        status = rs.getString("status");
    }

}catch(Exception e){
    out.println("Error loading dashboard");
}finally{
    if(rs!=null) rs.close();
    if(ps!=null) ps.close();
    if(con!=null) con.close();
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Dashboard</title>
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap" rel="stylesheet">

<style>
body {
    margin:0;
    font-family:'Poppins',sans-serif;
    background:#f1f4f9;
}

/* TOP NAVBAR */
.navbar {
    height:60px;
    background:#0d6efd;
    color:white;
    display:flex;
    align-items:center;
    justify-content:space-between;
    padding:0 25px;
    box-shadow:0 2px 8px rgba(0,0,0,0.1);
}
.navbar h2 { margin:0; font-weight:500; }
.navbar .logout { color:white; text-decoration:none; }

/* SIDEBAR */
.sidebar {
    width:240px;
    height:100vh;
    background:#111827;
    position:fixed;
    top:60px;
    left:0;
    padding-top:20px;
}
.sidebar a {
    display:block;
    padding:12px 25px;
    color:#cbd5e1;
    text-decoration:none;
    font-size:14px;
    transition:0.3s;
}
.sidebar a:hover {
    background:#1f2937;
    color:white;
}

/* CONTENT */
.content {
    margin-left:240px;
    margin-top:60px;
    padding:30px;
}

/* CARDS GRID */
.cards {
    display:grid;
    grid-template-columns:repeat(auto-fit,minmax(220px,1fr));
    gap:20px;
    margin-bottom:25px;
}

.card {
    background:white;
    padding:20px;
    border-radius:10px;
    box-shadow:0 5px 15px rgba(0,0,0,0.08);
}
.card h3 {
    margin:0;
    font-size:15px;
    color:#6c757d;
}
.card p {
    font-size:22px;
    margin:8px 0 0;
    font-weight:600;
    color:#111;
}

/* STATUS BADGE */
.badge {
    padding:5px 12px;
    border-radius:20px;
    font-size:12px;
    color:white;
}
.PAID { background:#198754; }
.PENDING { background:#dc3545; }
.PARTIAL { background:#ffc107; color:black; }

.welcome {
    font-size:18px;
    margin-bottom:15px;
}
.logout-btn {
    background: linear-gradient(45deg, #ff4d4d, #ff1a1a);
    color: white;
    padding: 8px 16px;
    border-radius: 25px;
    text-decoration: none;
    font-size: 13px;
    font-weight: 500;
    transition: 0.3s ease;
    box-shadow: 0 4px 10px rgba(0,0,0,0.15);
}

.logout-btn:hover {
    background: linear-gradient(45deg, #e60000, #cc0000);
    transform: translateY(-2px);
    box-shadow: 0 6px 14px rgba(0,0,0,0.25);
}

</style>
</head>

<body>

<div class="navbar">
    <h2>University Portal</h2>
    <div>
        Welcome, <%=name%> |
        <a href="studentLogin.jsp" class="logout-btn">⎋ Logout</a>
        
    </div>
</div>

<div class="sidebar">
    <a href="studentDashboard.jsp">🏠 Dashboard</a>
    <a href="ViewAttendance.jsp">📅 Attendance</a>
    <a href="ViewResults.jsp">📊 Results</a>
    <a href="studentDashboard.jsp">💰 Fees</a>
</div>

<div class="content">

    <div class="welcome">Student Overview</div>

    <div class="cards">
        <div class="card">
            <h3>Course</h3>
            <p><%=course%></p>
        </div>

        <div class="card">
            <h3>Total Fee</h3>
            <p>₹ <%=total%></p>
        </div>

        <div class="card">
            <h3>Paid</h3>
            <p>₹ <%=paid%></p>
        </div>

        <div class="card">
            <h3>Due</h3>
            <p>₹ <%=due%></p>
        </div>
    </div>

    <div class="card">
        <h3>Fee Status</h3>
        <span class="badge <%=status%>"><%=status%></span>
    </div>

</div>

</body>
</html>
