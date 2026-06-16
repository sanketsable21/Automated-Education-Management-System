<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.sql.*" %>
<%@ page import="Automated_Software.DBConnection" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Fees Details</title>
    <style>
        body { font-family: Arial; background:#f4f6f9; padding:20px; }
        h2 { text-align:center; margin-bottom:20px; }

        .dashboard { display:flex; gap:20px; margin-bottom:25px; flex-wrap:wrap; }
        .card { flex:1; min-width:200px; padding:20px; border-radius:8px; color:white; text-align:center; }
        .blue{background:#3498db;} .green{background:#2ecc71;}
        .red{background:#e74c3c;} .purple{background:#9b59b6;}

        table { width:100%; border-collapse:collapse; background:white; }
        th { background:#2c3e50; color:white; padding:10px; }
        td { padding:8px; text-align:center; border-bottom:1px solid #ddd; }

        .paid{color:green;font-weight:bold;}
        .due{color:red;font-weight:bold;}
        .partial{color:orange;font-weight:bold;}

        .btn {
            padding:6px 10px; border-radius:5px;
            text-decoration:none; color:white; font-size:13px;
            margin:2px; display:inline-block;
        }
        .edit{background:#27ae60;}
        .delete{background:#c0392b;}
        .receipt{background:#f39c12;}

        .back-btn{
            display:block; width:200px; margin:25px auto;
            padding:10px; text-align:center;
            background:#2ecc71; color:white;
            text-decoration:none; border-radius:5px;
        }
    </style>
</head>
<body>

<h2>Student Fees Details</h2>

<%
int totalStudents = 0;
double totalCollected = 0;
double totalPending = 0;
int fullyPaid = 0;

try(Connection con = DBConnection.getConnection()) {

    Statement st = con.createStatement();

    ResultSet rs1 = st.executeQuery("SELECT COUNT(DISTINCT student_id) FROM fees WHERE student_id IS NOT NULL");
    if(rs1.next()) totalStudents = rs1.getInt(1);

    rs1 = st.executeQuery("SELECT IFNULL(SUM(paid_amount),0) FROM fees");
    if(rs1.next()) totalCollected = rs1.getDouble(1);

    rs1 = st.executeQuery("SELECT IFNULL(SUM(due_amount),0) FROM fees");
    if(rs1.next()) totalPending = rs1.getDouble(1);

    rs1 = st.executeQuery("SELECT COUNT(DISTINCT student_id) FROM fees WHERE due_amount=0");
    if(rs1.next()) fullyPaid = rs1.getInt(1);
%>

<div class="dashboard">
    <div class="card blue">Total Students<br><span><%= totalStudents %></span></div>
    <div class="card green">Total Collected<br><span>&#8377; <%= totalCollected %></span></div>
    <div class="card red">Total Pending<br><span>&#8377; <%= totalPending %></span></div>
    <div class="card purple">Fully Paid Students<br><span><%= fullyPaid %></span></div>
</div>

<table>
<tr>
    <th>Date</th>
    <th>Student ID</th>
    <th>Name</th>
    <th>Course</th>
    <th>Total Fee</th>
    <th>Paid</th>
    <th>Due</th>
    <th>Status</th>
    <th>Actions</th>
</tr>

<%
PreparedStatement ps = con.prepareStatement(
    "SELECT f.*, s.name FROM fees f " +
    "LEFT JOIN student_accounts s ON f.student_id = s.student_id " +
    "ORDER BY f.payment_date DESC");

ResultSet rs = ps.executeQuery();

while(rs.next()){
    double due = rs.getDouble("due_amount");
    String status = (due==0) ? "PAID" : (rs.getDouble("paid_amount")==0) ? "DUE" : "PARTIAL";
%>

<tr>
    <td><%= rs.getDate("payment_date") != null ? rs.getDate("payment_date") : "-" %></td>
    <td>STU<%= rs.getInt("student_id") %></td>
    <td><%= rs.getString("name") != null ? rs.getString("name") : "-" %></td>
    <td><%= rs.getString("course") != null ? rs.getString("course") : "-" %></td>
    <td>&#8377; <%= rs.getDouble("total_fee") %></td>
    <td>&#8377; <%= rs.getDouble("paid_amount") %></td>
    <td>&#8377; <%= due %></td>
    <td class="<%= status.equals("PAID")?"paid":status.equals("PARTIAL")?"partial":"due" %>">
        <%= status %>
    </td>
    <td>
        <a href="editFees.jsp?fee_id=<%= rs.getInt("fee_id") %>" class="btn edit">Edit</a>
        <a href="DeleteFeeServlet?fee_id=<%= rs.getInt("fee_id") %>" 
           class="btn delete"
           onclick="return confirm('Delete this record?');">Delete</a>
        <a href="DownloadReceiptServlet?fee_id=<%= rs.getInt("fee_id") %>" class="btn receipt">Receipt</a>
    </td>
</tr>

<%
}
rs.close();
ps.close();
%>

</table>

<a href="fees.jsp" class="back-btn">Back to Dashboard</a>

<%
} catch(Exception e){
%>
<h3 style="color:red;text-align:center;">Database Error: <%= e.getMessage() %></h3>
<%
}
%>

</body>
</html>
