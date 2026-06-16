<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="Automated_Software.DBConnection" %>

<%
    String feeId = request.getParameter("fee_id");

    double total = 0, paid = 0, due = 0;
    String date = "", status = "", course = "";

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        con = DBConnection.getConnection();
        ps = con.prepareStatement("SELECT * FROM fees WHERE fee_id=?");
        ps.setInt(1, Integer.parseInt(feeId));
        rs = ps.executeQuery();

        if(rs.next()){
            total = rs.getDouble("total_fee");
            paid = rs.getDouble("paid_amount");
            due = rs.getDouble("due_amount");
            date = rs.getString("payment_date");
            status = rs.getString("status");
            course = rs.getString("course");
        }
    } catch(Exception e){
        out.println("Error loading fee data");
    } finally {
        if(rs!=null) rs.close();
        if(ps!=null) ps.close();
        if(con!=null) con.close();
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Fee Record</title>

<style>
    body {
        margin: 0;
        font-family: 'Segoe UI', Tahoma, sans-serif;
        background: linear-gradient(135deg, #eef2f7, #d9e4f5);
    }
    .container {
        width: 500px;
        margin: 60px auto;
        background: #fff;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0 8px 25px rgba(0,0,0,0.1);
    }
    h2 { text-align:center; color:#2c3e50; }
    label { font-weight:600; margin-top:15px; display:block; }
    input, select {
        width:100%;
        padding:10px;
        border-radius:6px;
        border:1px solid #ccd1d9;
        margin-top:5px;
    }
    input[type="submit"] {
        margin-top:20px;
        background:#3498db;
        color:#fff;
        border:none;
        font-weight:bold;
        cursor:pointer;
    }
    input[type="submit"]:hover { background:#2980b9; }

    .back-btn {
        display:inline-block;
        margin-top:20px;
        padding:10px 18px;
        background:#2c3e50;
        color:white;
        text-decoration:none;
        border-radius:6px;
    }
</style>
</head>
<body>

<div class="container">
    <h2>Edit Fee Record</h2>

    <form action="UpdateFeeServlet" method="post">
        <input type="hidden" name="fee_id" value="<%=feeId%>">

        <label>Course</label>
        <input type="text" name="course" value="<%=course%>" required>

        <label>Total Fee (&#8377;)</label>
        <input type="number" step="0.01" name="total_fee" value="<%=total%>" required>

        <label>Paid Amount (&#8377;)</label>
        <input type="number" step="0.01" name="paid_amount" value="<%=paid%>" required>

        <label>Due Amount (&#8377;)</label>
        <input type="number" step="0.01" name="due_amount" value="<%=due%>" required>

        <label>Payment Date</label>
        <input type="date" name="payment_date" value="<%=date%>" required>

        <label>Status</label>
        <select name="status">
            <option <%=status.equals("PAID")?"selected":""%>>PAID</option>
            <option <%=status.equals("PENDING")?"selected":""%>>PENDING</option>
        </select>

        <input type="submit" value="Update Fee">
    </form>

    <a href="fees.jsp" class="back-btn">← Back to Dashboard</a>
</div>

</body>
</html>
