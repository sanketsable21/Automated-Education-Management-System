<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    // ✅ Session-based access control
    HttpSession sessionObj = request.getSession(false);
    if (sessionObj == null || sessionObj.getAttribute("username") == null) {
        response.sendRedirect("login.html");
        return;
    }

    String adminName = (String) sessionObj.getAttribute("username");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard | Automated Software</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap" rel="stylesheet">
    <style>
        body {
            font-family: 'Poppins', sans-serif;
            margin: 0;
            background: linear-gradient(135deg, #4facfe, #00f2fe);
            color: #333;
        }

        header {
            background: #004aad;
            color: white;
            padding: 20px;
            text-align: center;
            font-size: 22px;
            font-weight: bold;
        }

        .dashboard {
            text-align: center;
            padding: 100px 20px;
            animation: fadeIn 1s ease-in;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        h1 span {
            color: #00f2fe;
        }

        .menu {
            margin-top: 50px;
            display: flex;
            justify-content: center;
            gap: 30px;
        }

        .menu a {
            text-decoration: none;
            background: linear-gradient(90deg, #4facfe, #00f2fe);
            color: white;
            padding: 18px 30px;
            border-radius: 12px;
            font-size: 18px;
            transition: 0.3s;
        }

        .menu a:hover {
            transform: scale(1.1);
            background: linear-gradient(90deg, #00f2fe, #4facfe);
        }

        .logout {
            position: fixed;
            top: 15px;
            right: 20px;
            background: #e63946;
            color: #fff;
            padding: 8px 14px;
            border-radius: 8px;
            text-decoration: none;
            font-size: 14px;
        }

        .logout:hover {
            background: #d62828;
        }
    </style>
</head>
<body>

    <header>
        Welcome, <%= adminName %> 👋 | Automated University System
    </header>

    <a href="LogoutServlet" class="logout">Logout</a>

    <div class="dashboard">
        <h1>Admin <span>Dashboard</span></h1>
        <p>Manage Students and Staff efficiently.</p>

        <div class="menu">
            <a href="index.html#studentSection">🎓 Add Student</a>
            <a href="index.html#staffSection">👨‍🏫 Add Staff</a>
            <a href="ViewServlet">📋 View Students</a>
            <a href="ViewStaffServlet">📋 View Staff</a>
        </div>
    </div>

</body>
</html>
