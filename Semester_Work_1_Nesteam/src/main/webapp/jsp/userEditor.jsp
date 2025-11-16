<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Редактировать профиль</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #1a1a2e;
            color: #fff;
            margin: 0;
            padding: 20px;
        }
        .container {
            max-width: 400px;
            margin: 0 auto;
        }
        .header {
            text-align: center;
            margin-bottom: 20px;
        }
        .header h1 {
            color: #e94560;
        }
        .back-btn {
            background: #4361ee;
            color: white;
            padding: 8px 15px;
            border-radius: 5px;
            text-decoration: none;
            display: inline-block;
            margin-bottom: 15px;
        }
        .back-btn:hover {
            background: #5372ff;
        }
        .profile-card {
            background: #16213e;
            border-radius: 10px;
            padding: 20px;
            border: 1px solid #2d4059;
        }
        .avatar-section {
            text-align: center;
            margin-bottom: 20px;
        }
        .avatar-img {
            width: 100px;
            height: 100px;
            border-radius: 50%;
            object-fit: cover;
            border: 2px solid #e94560;
            margin-bottom: 10px;
        }
        .file-input {
            background: #2d4059;
            color: #fff;
            padding: 5px;
            border-radius: 5px;
            width: 100%;
        }
        .form-group {
            margin-bottom: 15px;
        }
        .form-input {
            width: 100%;
            padding: 8px;
            border: 1px solid #2d4059;
            border-radius: 5px;
            background: #0f3460;
            color: #fff;
        }
        .submit-btn {
            background: #4ecca3;
            color: white;
            border: none;
            padding: 10px;
            border-radius: 5px;
            cursor: pointer;
            width: 100%;
            font-weight: bold;
        }
        .submit-btn:hover {
            background: #5edcb3;
        }
        .error {
            background: #e94560;
            color: white;
            padding: 10px;
            border-radius: 5px;
            margin-bottom: 15px;
            text-align: center;
        }
    </style>
</head>
<body>
<div class="container">
    <a href="/user_menu" class="back-btn">← Назад</a>

    <div class="header">
        <h1>Редактировать профиль</h1>
    </div>

    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <div class="profile-card">
        <form action="/user_editor" method="post" enctype="multipart/form-data">

            <div class="avatar-section">
                <img src="${avatarUrl}" alt="Аватар" class="avatar-img"/>
                <input type="file" name="avatar" accept="image/*" class="file-input"/>
            </div>

            <div class="form-group">
                <label>Логин:</label>
                <input type="text" name="login" value="${user.login}" class="form-input" required/>
            </div>

            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="email" value="${user.email}" class="form-input" required/>
            </div>

            <button type="submit" class="submit-btn">Сохранить</button>
        </form>
    </div>
</div>
</body>
</html>