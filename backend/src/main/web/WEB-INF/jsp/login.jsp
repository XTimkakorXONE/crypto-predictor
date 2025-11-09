<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Login</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #2c1a1a 0%, #1a0f0f 100%);
            color: #fff;
            min-height: 100vh;
            padding: 40px 20px;
        }

        .main-container {
            max-width: 1200px;
            margin: 0 auto;
        }

        .header {
            text-align: center;
            margin-bottom: 60px;
        }

        h1 {
            font-size: 3.5rem;
            background: linear-gradient(135deg, #ff8c42, #ff6b35, #ffa95e);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
            margin-bottom: 15px;
            font-weight: 800;
            text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.3);
        }

        .subtitle {
            color: #ccb7a8;
            font-size: 1.3rem;
            letter-spacing: 1px;
        }

        .dashboard {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 30px;
            margin-bottom: 50px;
        }

        .card {
            background: linear-gradient(145deg, #3a2626, #2d1e1e);
            border-radius: 20px;
            padding: 35px 30px;
            text-align: center;
            box-shadow: 0 15px 35px rgba(255, 107, 53, 0.1);
            border: 1px solid rgba(255, 140, 66, 0.2);
            transition: all 0.3s ease;
            position: relative;
            overflow: hidden;
        }

        .card::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            height: 3px;
            background: linear-gradient(90deg, #ff8c42, #ff6b35, #ff8c42);
        }

        .card:hover {
            transform: translateY(-10px);
            box-shadow: 0 20px 40px rgba(255, 107, 53, 0.2);
            border-color: rgba(255, 140, 66, 0.4);
        }

        .card-icon {
            font-size: 3rem;
            margin-bottom: 20px;
        }

        .card h2 {
            font-size: 1.5rem;
            background: linear-gradient(135deg, #ff8c42, #ffa95e);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
            margin-bottom: 15px;
            font-weight: 700;
        }

        .card p {
            color: #ccb7a8;
            margin-bottom: 25px;
            line-height: 1.6;
        }

        .card-btn {
            display: inline-flex;
            align-items: center;
            gap: 8px;
            padding: 12px 25px;
            background: linear-gradient(135deg, #ff8c42, #ff6b35);
            color: #2c1a1a;
            text-decoration: none;
            border-radius: 12px;
            font-weight: 700;
            transition: all 0.3s ease;
            box-shadow: 0 4px 15px rgba(255, 107, 53, 0.3);
        }

        .card-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 20px rgba(255, 107, 53, 0.4);
            color: #2c1a1a;
        }

        .converter-section {
            background: linear-gradient(145deg, #3a2626, #2d1e1e);
            border-radius: 25px;
            padding: 45px;
            box-shadow: 0 20px 40px rgba(255, 107, 53, 0.15);
            border: 1px solid rgba(255, 140, 66, 0.3);
            position: relative;
            overflow: hidden;
        }

        .converter-section::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            height: 3px;
            background: linear-gradient(90deg, #ff8c42, #ff6b35, #ff8c42);
        }

        .converter-title {
            text-align: center;
            margin-bottom: 35px;
        }

        .converter-title h2 {
            font-size: 2.2rem;
            background: linear-gradient(135deg, #ff8c42, #ffa95e);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
            margin-bottom: 10px;
            font-weight: 700;
        }

        .converter-title p {
            color: #ccb7a8;
            font-size: 1.1rem;
        }

        .converter-form {
            max-width: 500px;
            margin: 0 auto;
        }

        .form-group {
            margin-bottom: 25px;
        }

        .form-group label {
            display: block;
            margin-bottom: 10px;
            color: #ccb7a8;
            font-weight: 600;
            font-size: 1.1rem;
        }

        .form-group input {
            width: 100%;
            padding: 16px 20px;
            background: rgba(45, 30, 30, 0.8);
            border: 2px solid rgba(255, 140, 66, 0.3);
            border-radius: 12px;
            color: #fff;
            font-size: 1.1rem;
            transition: all 0.3s ease;
        }

        .form-group input:focus {
            outline: none;
            border-color: #ff8c42;
            box-shadow: 0 0 0 3px rgba(255, 140, 66, 0.2);
            background: rgba(58, 38, 38, 0.9);
        }

        .form-group input::placeholder {
            color: #8a7a6d;
        }

        .submit-btn {
            width: 100%;
            padding: 18px;
            background: linear-gradient(135deg, #ff8c42, #ff6b35);
            color: #2c1a1a;
            border: none;
            border-radius: 12px;
            font-size: 1.2rem;
            font-weight: 700;
            cursor: pointer;
            transition: all 0.3s ease;
            text-transform: uppercase;
            letter-spacing: 1px;
            margin-top: 10px;
        }

        .submit-btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 8px 25px rgba(255, 107, 53, 0.4);
        }

        .glow-effect {
            position: absolute;
            width: 200px;
            height: 200px;
            background: radial-gradient(circle, rgba(255, 107, 53, 0.15) 0%, transparent 70%);
            border-radius: 50%;
            bottom: -100px;
            right: -100px;
            z-index: 0;
        }

        .features-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
            gap: 25px;
            margin-top: 50px;
        }

        .feature-item {
            display: flex;
            align-items: center;
            gap: 15px;
            padding: 20px;
            background: rgba(255, 140, 66, 0.1);
            border-radius: 12px;
            border: 1px solid rgba(255, 140, 66, 0.2);
        }

        .feature-icon {
            font-size: 1.5rem;
            color: #ff8c42;
        }

        .feature-text {
            color: #ccb7a8;
            font-weight: 500;
        }

        @media (max-width: 768px) {
            .dashboard {
                grid-template-columns: 1fr;
            }

            .converter-section {
                padding: 30px 25px;
            }

            h1 {
                font-size: 2.5rem;
            }

            .card {
                padding: 25px 20px;
            }
        }

        .fade-in {
            animation: fadeInUp 0.8s ease-out;
        }

        @keyframes fadeInUp {
            from {
                opacity: 0;
                transform: translateY(30px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .pulse {
            animation: pulse 3s infinite;
        }

        @keyframes pulse {
            0%, 100% {
                box-shadow: 0 15px 35px rgba(255, 107, 53, 0.1);
            }
            50% {
                box-shadow: 0 15px 35px rgba(255, 107, 53, 0.2);
            }
        }
    </style>
</head>
<body>
<div class="main-container">
    <h2>The Crypto Predictor</h2>
    <h3>More Game - More Pain</h3>
    <div>
        <form action="/login" method="post" class="login_form">
            <h2>Форма логина</h2>
            <div>
                <label for="Email">Email</label>
                <input type="text" placeholder="your@gmail.com" name="email" value="">
            </div>
            <div>
                <label for="Password">Password</label>
                <input type="password" placeholder="your_password" name="password" value="">
            </div>
            <div>
                <button type="submit">Submit</button>
            </div>
            <div>
                <span class="question">Haven't account ?</span><span class="registration">Let's</span>
            </div>
            <a href="/registration">registration</a>
        </form>
    </div>
</div>
</body>
</html>
