<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Регистрация</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #1a1a2e;
            color: #fff;
            margin: 0;
            padding: 20px;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .container {
            max-width: 500px;
            width: 100%;
        }
        .header {
            text-align: center;
            margin-bottom: 40px;
        }
        .header h2 {
            color: #e94560;
            font-size: 2.5em;
            margin-bottom: 10px;
        }
        .form-card {
            background: linear-gradient(145deg, #16213e, #0f3460);
            border-radius: 20px;
            padding: 40px;
            border: 1px solid #2d4059;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
        }
        .form-group {
            margin-bottom: 25px;
        }
        label {
            display: block;
            color: #ccc;
            margin-bottom: 8px;
            font-weight: bold;
            font-size: 1.1em;
        }
        input[type="text"], input[type="password"] {
            width: 100%;
            padding: 15px;
            border: 2px solid #2d4059;
            border-radius: 10px;
            background: #0f3460;
            color: #fff;
            font-size: 1.1em;
            transition: all 0.3s ease;
            box-sizing: border-box;
        }
        input[type="text"]:focus, input[type="password"]:focus {
            outline: none;
            border-color: #e94560;
            box-shadow: 0 0 10px rgba(233, 69, 96, 0.3);
        }
        input[type="text"]::placeholder, input[type="password"]::placeholder {
            color: #666;
        }
        .btn-group {
            display: grid;
            gap: 15px;
            margin-top: 30px;
        }
        .btn {
            background: linear-gradient(145deg, #e94560, #c73550);
            color: white;
            border: none;
            padding: 18px;
            border-radius: 15px;
            cursor: pointer;
            font-size: 1.2em;
            font-weight: bold;
            transition: all 0.3s ease;
            text-decoration: none;
            text-align: center;
            box-shadow: 0 4px 15px rgba(233, 69, 96, 0.3);
        }
        .btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 6px 20px rgba(233, 69, 96, 0.4);
            background: linear-gradient(145deg, #ff5570, #e94560);
        }
        .btn-secondary {
            background: linear-gradient(145deg, #2d4059, #1a2a3a);
        }
        .btn-secondary:hover {
            background: linear-gradient(145deg, #3d5069, #2a3a4a);
        }
        .error-messages {
            background: rgba(233, 69, 96, 0.1);
            border: 1px solid #e94560;
            border-radius: 10px;
            padding: 15px;
            margin-bottom: 20px;
        }
        .error-messages ul {
            margin: 0;
            padding-left: 20px;
        }
        .error-messages li {
            color: #e94560;
            margin-bottom: 5px;
        }
        .error-messages li:last-child {
            margin-bottom: 0;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h2>Регистрация</h2>
    </div>

    <div class="form-card">
        <c:if test="${not empty errors}">
            <div class="error-messages">
                <ul>
                    <c:forEach var="error" items="${errors}">
                        <li>${error}</li>
                    </c:forEach>
                </ul>
            </div>
        </c:if>

        <form action="/registration" method="post">
            <div class="form-group">
                <label for="login">Логин:</label>
                <input type="text" id="login" name="login" placeholder="Введите логин" maxlength="120"
                       value="${param.login != null ? param.login : login != null ? login : ''}" required>
            </div>
            <div class="form-group">
                <label for="email">Email:</label>
                <input type="text" id="email" name="email" placeholder="Введите email" maxlength="120"
                       value="${param.email != null ? param.email : email != null ? email : ''}" required>
            </div>
            <div class="form-group">
                <label for="hashPassword">Пароль:</label>
                <input type="password" id="hashPassword" name="hashPassword" placeholder="Введите пароль" maxlength="120" required>
            </div>

            <div class="btn-group">
                <input type="submit" value="Зарегистрироваться" class="btn">
            </div>
        </form>

        <form action="/signIn" method="get">
            <div class="btn-group">
                <input type="submit" value="Войти" class="btn btn-secondary">
            </div>
        </form>
    </div>
</div>
</body>
</html>