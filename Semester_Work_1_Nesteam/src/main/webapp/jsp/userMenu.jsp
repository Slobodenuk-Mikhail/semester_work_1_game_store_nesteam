<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Меню пользователя</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #1a1a2e;
            color: #fff;
            margin: 0;
            padding: 20px;
            min-height: 100vh;
        }
        .container {
            max-width: 800px;
            margin: 0 auto;
        }
        .header {
            text-align: center;
            margin-bottom: 40px;
        }
        .header h1 {
            color: #e94560;
            font-size: 2.5em;
            margin-bottom: 10px;
        }
        .welcome-text {
            color: #ccc;
            font-size: 1.2em;
        }
        .user-card {
            background: linear-gradient(145deg, #16213e, #0f3460);
            border-radius: 20px;
            padding: 30px;
            margin-bottom: 30px;
            border: 1px solid #2d4059;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
        }
        .info-item {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 0;
            border-bottom: 1px solid #2d4059;
        }
        .info-item:last-child {
            border-bottom: none;
        }
        .info-label {
            color: #ccc;
            font-weight: bold;
        }
        .info-value {
            color: #4ecca3;
            font-weight: bold;
        }
        .actions-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 15px;
            margin-top: 30px;
        }
        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            gap: 8px;
            padding: 15px 20px;
            border: none;
            border-radius: 12px;
            cursor: pointer;
            font-size: 1.1em;
            font-weight: bold;
            transition: all 0.3s ease;
            text-decoration: none;
            text-align: center;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.2);
        }
        .btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.4);
            text-decoration: none;
            color: white;
        }
        .btn-library {
            background: linear-gradient(145deg, #4ecca3, #3db391);
            color: white;
        }
        .btn-library:hover {
            background: linear-gradient(145deg, #5edcb3, #4ecca3);
            box-shadow: 0 6px 20px rgba(78, 204, 163, 0.4);
        }
        .btn-logout {
            background: linear-gradient(145deg, #e94560, #c73550);
            color: white;
        }
        .btn-logout:hover {
            background: linear-gradient(145deg, #ff5570, #e94560);
            box-shadow: 0 6px 20px rgba(233, 69, 96, 0.4);
        }
        .btn-balance {
            background: linear-gradient(145deg, #f9c74f, #f8961e);
            color: #1a1a2e;
        }
        .btn-balance:hover {
            background: linear-gradient(145deg, #ffd76f, #f9c74f);
            box-shadow: 0 6px 20px rgba(248, 150, 30, 0.4);
            color: #1a1a2e;
        }
        .btn-achievement {
            background: linear-gradient(145deg, #9d4edd, #7b2cbf);
            color: white;
        }
        .btn-achievement:hover {
            background: linear-gradient(145deg, #ad5eed, #9d4edd);
            box-shadow: 0 6px 20px rgba(157, 78, 221, 0.4);
        }
        .btn-group {
            display: flex;
            gap: 15px;
            margin-top: 15px;
        }
        .btn-group form {
            flex: 1;
        }
        .btn-group .btn {
            width: 100%;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .catalog-btn {
            background: linear-gradient(145deg, #4361ee, #3a56d4);
            color: white;
            display: block;
            width: 100%;
            text-align: center;
            font-size: 1.3em;
            padding: 20px;
            margin-top: 20px;
            text-decoration: none;
        }
        .catalog-btn:hover {
            background: linear-gradient(145deg, #5372ff, #4361ee);
            box-shadow: 0 6px 20px rgba(67, 97, 238, 0.4);
            color: white;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h1>👤 Меню пользователя 👤</h1>
        <div class="welcome-text">Добро пожаловать, <span style="color: #e94560;"><c:out value="${user.login}"/></span>!</div>
    </div>

    <div class="user-card">
        <div class="avatar-section" style="text-align: center; margin-bottom: 20px;">
            <img src="${user.avatarId != null && user.avatarId != 0 ? '/uploaded/files?id=' += user.avatarId : '/img/default_avatar.jpg'}"
                 alt="Аватар"
                 style="width: 80px; height: 80px; border-radius: 50%; object-fit: cover; border: 2px solid #e94560;"
                 onerror="this.src='/img/default_avatar.jpg'"/>
        </div>
        <form action="/user_editor" method="get">
            <button type="submit" class="btn" style="background: linear-gradient(145deg, #9d4edd, #7b2cbf); color: white;">✏️ Редактировать профиль</button>
        </form>
        <div class="info-item">
            <span class="info-label">Логин:</span>
            <span class="info-value"><c:out value="${user.login}"/></span>
        </div>
        <div class="info-item">
            <span class="info-label">Логин:</span>
            <span class="info-value"><c:out value="${user.login}"/></span>
        </div>
        <div class="info-item">
            <span class="info-label">Email:</span>
            <span class="info-value"><c:out value="${user.email}"/></span>
        </div>
        <div class="info-item">
            <span class="info-label">Баланс:</span>
            <span class="info-value"><c:out value="${user.balance}"/> $</span>
        </div>
        <div class="info-item">
            <span class="info-label">Опыт:</span>
            <span class="info-value"><c:out value="${user.level}"/></span>
        </div>
        <div class="btn-group">
            <form action="/top_up_balance" method="get">
                <button type="submit" class="btn btn-balance">🤑 Пополнить баланс</button>
            </form>
            <form action="/user_library" method="get">
                <button type="submit" class="btn btn-library">🕹️ Моя библиотека</button>
            </form>
            <form action="/achievement_users_catalog" method="get">
                <button type="submit" class="btn btn-achievement">🏆 Мои достижения</button>
            </form>

            <form action="/logout" method="get">
                <button type="submit" class="btn btn-logout">Выйти</button>
            </form>
        </div>

    </div>

    <a href="/game_catalog" class="btn catalog-btn">🎮 Перейти в каталог игр 🎮</a>
</div>
</body>
</html>