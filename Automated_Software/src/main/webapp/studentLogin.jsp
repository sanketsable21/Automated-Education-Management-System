<!DOCTYPE html>
<html>
<head>
    <title>Student Login</title>

    <style>
        body {
            margin: 0;
            font-family: 'Segoe UI', Tahoma, sans-serif;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: linear-gradient(-45deg, #1e3c72, #2a5298, #4e73df, #1cc88a);
            background-size: 400% 400%;
            animation: gradientBG 12s ease infinite;
        }

        @keyframes gradientBG {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        .login-box {
            background: #ffffff;
            padding: 35px 40px;
            border-radius: 12px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.15);
            width: 350px;
            text-align: center;
        }

        h2 {
            margin-bottom: 20px;
            color: #2c3e50;
        }

        .error-msg {
            background: #ffe6e6;
            color: #c0392b;
            padding: 8px;
            border-radius: 5px;
            margin-bottom: 15px;
            font-size: 14px;
            display: none; /* Show dynamically when error exists */
        }

        label {
            display: block;
            text-align: left;
            font-weight: 600;
            margin-bottom: 6px;
            color: #34495e;
        }

        input[type="text"],
        input[type="password"] {
            width: 100%;
            padding: 10px;
            border-radius: 6px;
            border: 1px solid #ccd1d9;
            margin-bottom: 15px;
            font-size: 14px;
            transition: 0.2s ease-in-out;
        }

        input:focus {
            border-color: #4e73df;
            outline: none;
            box-shadow: 0 0 6px rgba(78,115,223,0.4);
        }

        .password-wrapper {
            position: relative;
        }

        .toggle-pass {
            position: absolute;
            right: 10px;
            top: 10px;
            cursor: pointer;
            font-size: 13px;
            color: #4e73df;
            font-weight: 600;
        }

        .remember {
            display: flex;
            align-items: center;
            font-size: 14px;
            margin-bottom: 15px;
            color: #2c3e50;
        }

        .remember input {
            margin-right: 8px;
        }

        button {
            width: 100%;
            padding: 12px;
            border: none;
            border-radius: 6px;
            background: #1cc88a;
            color: white;
            font-size: 15px;
            font-weight: bold;
            cursor: pointer;
            transition: 0.3s;
        }

        button:hover {
            background: #17a673;
        }

        .register-link {
            margin-top: 15px;
            font-size: 14px;
        }

        .register-link a {
            color: #4e73df;
            text-decoration: none;
            font-weight: 600;
        }

        .register-link a:hover {
            text-decoration: underline;
        }

        .back-btn {
            display: inline-block;
            margin-top: 18px;
            padding: 8px 14px;
            background: #2c3e50;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-size: 13px;
            transition: 0.3s;
        }

        .back-btn:hover {
            background: #1a252f;
        }
    </style>

    <script>
        function togglePassword() {
            var passField = document.getElementById("password");
            var toggleText = document.getElementById("toggleText");

            if (passField.type === "password") {
                passField.type = "text";
                toggleText.innerText = "Hide";
            } else {
                passField.type = "password";
                toggleText.innerText = "Show";
            }
        }
    </script>
</head>

<body>

<div class="login-box">
    <h2>🎓 Student Login</h2>

    <!-- Example error message (show via servlet if login fails) -->
    <% if(request.getParameter("error") != null) { %>
        <div class="error-msg" style="display:block;">
            Invalid Student ID or Password
        </div>
    <% } %>

    <form action="StudentLoginServlet" method="post">
        <label>Student ID</label>
        <input type="text" name="student_id" required>

        <label>Password</label>
        <div class="password-wrapper">
            <input type="password" name="password" id="password" required>
            <span class="toggle-pass" onclick="togglePassword()" id="toggleText">Show</span>
        </div>

        <div class="remember">
            <input type="checkbox" name="rememberMe">
            Remember Me
        </div>

        <button type="submit">Login</button>
    </form>

    <div class="register-link">
        New student? <a href="studentRegister.jsp">Register Here</a>
    </div>

    <a href="Main.html" class="back-btn">⬅ Back to Home</a>
</div>

</body>
</html>
