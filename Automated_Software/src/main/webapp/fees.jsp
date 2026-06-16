<!DOCTYPE html>
<html>
<head>
    <title>Fees Management</title>

    <!-- Google Font -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">

    <!-- Font Awesome Icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Poppins', sans-serif;
        }

        body {
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: linear-gradient(-45deg, #1e3c72, #2a5298, #6a11cb, #2575fc);
            background-size: 400% 400%;
            animation: gradientMove 12s ease infinite;
            overflow: hidden;
        }

        @keyframes gradientMove {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        .bg-bubble {
            position: absolute;
            border-radius: 50%;
            filter: blur(60px);
            opacity: 0.4;
            animation: float 8s infinite alternate ease-in-out;
        }

        .bubble1 { width: 300px; height: 300px; background: #ff6ec4; top: 10%; left: 15%; }
        .bubble2 { width: 250px; height: 250px; background: #00f2fe; bottom: 10%; right: 20%; }
        .bubble3 { width: 200px; height: 200px; background: #fddb92; bottom: 30%; left: 35%; }

        @keyframes float {
            from { transform: translateY(0px); }
            to { transform: translateY(-40px); }
        }

        .container {
            position: relative;
            background: rgba(255, 255, 255, 0.12);
            backdrop-filter: blur(18px);
            padding: 50px 45px;
            border-radius: 20px;
            box-shadow: 0 8px 32px rgba(0,0,0,0.3);
            text-align: center;
            width: 400px;
            color: white;
            animation: fadeIn 1s ease-in-out;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(30px); }
            to { opacity: 1; transform: translateY(0); }
        }

        h1 {
            margin-bottom: 35px;
            font-size: 26px;
            letter-spacing: 1px;
        }

        h1 i {
            margin-right: 10px;
            color: #ffeaa7;
        }

        .btn {
            display: block;
            width: 100%;
            padding: 14px;
            margin: 12px 0;
            font-size: 16px;
            text-decoration: none;
            color: white;
            border-radius: 10px;
            transition: 0.3s ease;
            font-weight: 600;
            position: relative;
            overflow: hidden;
        }

        .btn i {
            margin-right: 8px;
        }

        .btn::before {
            content: "";
            position: absolute;
            width: 100%;
            height: 100%;
            top: 0;
            left: -100%;
            background: rgba(255,255,255,0.25);
            transition: 0.4s;
        }

        .btn:hover::before {
            left: 100%;
        }

        .btn:hover {
            transform: scale(1.05);
        }

        .add { background: linear-gradient(45deg, #00c9ff, #92fe9d); }
        .view { background: linear-gradient(45deg, #ff758c, #ff7eb3); }
        .back { background: linear-gradient(45deg, #bdc3c7, #2c3e50); }
    </style>
</head>
<body>

<div class="bg-bubble bubble1"></div>
<div class="bg-bubble bubble2"></div>
<div class="bg-bubble bubble3"></div>

<div class="container">
    <h1><i class="fas fa-money-bill-wave"></i> Fees Management</h1>

    <a href="addFees.jsp" class="btn add">
        <i class="fas fa-plus-circle"></i> Add Fees
    </a>

    <a href="viewFees.jsp" class="btn view">
        <i class="fas fa-table"></i> View Fees
    </a>

    <a href="index.html" class="btn back">
        <i class="fas fa-arrow-left"></i> Back to Admin Dashboard
    </a>
</div>

</body>
</html>
