<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="Automated_Software.DBConnection" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student Fee</title>

<style>
    body {
        margin: 0;
        font-family: 'Segoe UI', Tahoma, sans-serif;
        background: linear-gradient(135deg, #eef2f7, #d9e4f5);
    }

    .container {
        width: 500px;
        margin: 60px auto;
        background: #ffffff;
        padding: 30px 35px;
        border-radius: 10px;
        box-shadow: 0 8px 25px rgba(0,0,0,0.1);
    }

    h2 {
        text-align: center;
        margin-bottom: 25px;
        color: #2c3e50;
    }

    label {
        font-weight: 600;
        color: #34495e;
        display: block;
        margin-top: 15px;
        margin-bottom: 6px;
    }

    select, input[type="text"], input[type="number"], input[type="date"] {
        width: 100%;
        padding: 10px;
        border-radius: 6px;
        border: 1px solid #ccd1d9;
        font-size: 14px;
        transition: 0.2s ease-in-out;
    }

    select:focus, input:focus {
        border-color: #3498db;
        outline: none;
        box-shadow: 0 0 5px rgba(52,152,219,0.4);
    }

    input[type="submit"] {
        width: 100%;
        margin-top: 25px;
        padding: 12px;
        border: none;
        border-radius: 6px;
        background: #2ecc71;
        color: white;
        font-size: 16px;
        font-weight: bold;
        cursor: pointer;
        transition: background 0.3s ease;
    }

    input[type="submit"]:hover {
        background: #27ae60;
    }

    .header-bar {
        text-align: center;
        margin-bottom: 10px;
        font-size: 13px;
        color: #7f8c8d;
    }

    .back-btn {
        display: inline-block;
        margin-top: 20px;
        padding: 10px 18px;
        background: linear-gradient(135deg, #34495e, #2c3e50);
        color: #fff;
        text-decoration: none;
        border-radius: 6px;
        font-size: 14px;
        font-weight: 600;
        transition: all 0.3s ease;
    }

    .back-btn:hover {
        background: linear-gradient(135deg, #2c3e50, #1a252f);
        transform: translateY(-2px);
        box-shadow: 0 4px 8px rgba(0,0,0,0.2);
    }

    .back-wrapper {
        text-align: center;
    }
</style>
</head>

<body>

<div class="container">
    <div class="header-bar">College Fee Management System</div>
    <h2>Add Student Fee Record</h2>

    <form action="AddFeeServlet" method="post">

        <label>Student</label>
        <select name="studentId" required>
            <option value="">-- Select Student --</option>

            <%
                Connection con = null;
                PreparedStatement ps = null;
                ResultSet rs = null;

                try {
                    con = DBConnection.getConnection();
                    ps = con.prepareStatement("SELECT student_id, name FROM student_accounts");
                    rs = ps.executeQuery();

                    while(rs.next()){
            %>
                <option value="<%=rs.getInt("student_id")%>">
                    ID <%=rs.getInt("student_id")%> - <%=rs.getString("name")%>
                </option>
            <%
                    }
                } catch(Exception e){
                    out.println("<option disabled>Error loading students</option>");
                } finally {
                    if(rs != null) rs.close();
                    if(ps != null) ps.close();
                    if(con != null) con.close();
                }
            %>

        </select>

        <label>Course</label>
        <input type="text" name="course" placeholder="Enter Course Name" required>

        <label>Total Fee (&#8377;)</label>
        <input type="number" step="0.01" name="total_fee" placeholder="Enter Total Fee" required>

        <label>Paid Amount (&#8377;)</label>
        <input type="number" step="0.01" name="paid_amount" placeholder="Enter Paid Amount" required>

        <label>Payment Date</label>
        <input type="date" name="payment_date" required>

        <input type="submit" value="Add Fee Record">

    </form>

    <div class="back-wrapper">
        <a href="fees.jsp" class="back-btn">← Back to Dashboard</a>
    </div>

</div>

</body>
</html>
