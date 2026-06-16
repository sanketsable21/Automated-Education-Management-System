<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
    <meta charset="UTF-8">

    <!-- Emoji Font Support -->
    <link href="https://fonts.googleapis.com/css2?family=Noto+Color+Emoji" rel="stylesheet">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: "Poppins", "Segoe UI Emoji", "Noto Color Emoji", sans-serif;
        }

        body {
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: linear-gradient(135deg, #667eea, #764ba2);
            overflow: hidden;
            animation: gradientMove 8s ease infinite alternate;
        }

        @keyframes gradientMove {
            0% { background: linear-gradient(135deg, #667eea, #764ba2); }
            100% { background: linear-gradient(135deg, #43cea2, #185a9d); }
        }

        /* Floating animated circles */
        .bubble {
            position: absolute;
            border-radius: 50%;
            background: rgba(255,255,255,0.15);
            animation: float 10s infinite ease-in-out;
        }

        .bubble:nth-child(1) { width: 200px; height: 200px; top: 10%; left: 15%; }
        .bubble:nth-child(2) { width: 150px; height: 150px; bottom: 15%; right: 20%; animation-delay: 2s; }
        .bubble:nth-child(3) { width: 120px; height: 120px; bottom: 25%; left: 10%; animation-delay: 4s; }

        @keyframes float {
            0%, 100% { transform: translateY(0px); }
            50% { transform: translateY(-25px); }
        }

        .register-box {
            position: relative;
            background: rgba(255, 255, 255, 0.15);
            backdrop-filter: blur(15px);
            padding: 40px;
            width: 350px;
            border-radius: 20px;
            box-shadow: 0 25px 45px rgba(0,0,0,0.2);
            color: white;
            animation: slideUp 1s ease;
        }

        @keyframes slideUp {
            from { opacity: 0; transform: translateY(40px); }
            to { opacity: 1; transform: translateY(0); }
        }

        h2 {
            text-align: center;
            margin-bottom: 25px;
            font-weight: 600;
        }

        .input-group {
            position: relative;
            margin-bottom: 20px;
        }

        input {
            width: 100%;
            padding: 12px 10px;
            border-radius: 8px;
            border: none;
            outline: none;
            font-size: 14px;
        }

        input:focus {
            box-shadow: 0 0 10px rgba(255,255,255,0.7);
            transform: scale(1.02);
            transition: 0.3s;
        }

        button {
            width: 100%;
            padding: 12px;
            border-radius: 10px;
            border: none;
            background: linear-gradient(45deg, #00c6ff, #0072ff);
            color: white;
            font-size: 15px;
            font-weight: 600;
            cursor: pointer;
            transition: 0.3s ease;
            box-shadow: 0 8px 18px rgba(0,0,0,0.2);
        }

        button:hover {
            transform: translateY(-3px) scale(1.05);
            box-shadow: 0 12px 25px rgba(0,0,0,0.3);
        }

        .login-link {
            text-align: center;
            margin-top: 15px;
            font-size: 13px;
        }

        .login-link a {
            color: white;
            text-decoration: underline;
        }
    </style>
</head>

<body>

    <div class="bubble"></div>
    <div class="bubble"></div>
    <div class="bubble"></div>

    <form class="register-box" action="StudentRegisterServlet" method="post">
        <h2>🎓 Student Registration</h2>

        <div class="input-group">
            <input type="text" name="name" placeholder="Full Name" required>
        </div>

        <div class="input-group">
            <input type="email" name="email" placeholder="Email Address" required>
        </div>

        <div class="input-group">
            <input type="text" name="course" placeholder="Course (CSE / AIML / IT)" required>
        </div>

        <div class="input-group">
            <input type="password" name="password" placeholder="Create Password" required>
        </div>

        <button type="submit">Register Now</button>

        <div class="login-link">
            Already registered? <a href="studentLogin.jsp">Login here</a>
        </div>
    </form>

</body>
</html>
