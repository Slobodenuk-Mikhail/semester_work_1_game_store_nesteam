<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Меню администратора</title>
    <style>
        /* Основные стили с фиолетовой темой */
        body {
            font-family: 'Arial', sans-serif;
            background: linear-gradient(135deg, #2d1b69 0%, #1a1033 100%);
            color: #ffffff;
            margin: 0;
            padding: 20px;
            min-height: 100vh;
        }

        .container {
            max-width: 1000px;
            margin: 0 auto;
            padding: 20px;
        }

        .header {
            text-align: center;
            margin-bottom: 40px;
            padding: 20px;
            background: rgba(106, 76, 204, 0.2);
            border-radius: 15px;
            border: 1px solid #6a4ccc;
        }

        .header h1 {
            color: #b19cd9;
            font-size: 2.5em;
            margin-bottom: 10px;
            text-shadow: 0 2px 4px rgba(0,0,0,0.5);
        }

        .welcome-text {
            color: #d8c3ff;
            font-size: 1.2em;
        }

        .admin-card {
            background: linear-gradient(145deg, #3d2a7a, #2a1d52);
            border-radius: 20px;
            padding: 30px;
            margin-bottom: 30px;
            border: 1px solid #4a378c;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
        }

        .info-item {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 0;
            border-bottom: 1px solid #4a378c;
        }

        .info-item:last-child {
            border-bottom: none;
        }

        .info-label {
            color: #d8c3ff;
            font-weight: bold;
        }

        .info-value {
            color: #8a6dff;
            font-weight: bold;
        }

        /* Сетка для кнопок админ-панели */
        .admin-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 15px;
            margin-top: 30px;
        }

        @media (max-width: 768px) {
            .admin-grid {
                grid-template-columns: 1fr;
            }
        }

        /* Стили для кнопок */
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

        .btn-logout {
            background: linear-gradient(145deg, #e94560, #c73550);
            color: white;
        }

        .btn-logout:hover {
            background: linear-gradient(145deg, #ff5570, #e94560);
            box-shadow: 0 6px 20px rgba(233, 69, 96, 0.4);
        }

        .btn-users {
            background: linear-gradient(145deg, #8a6dff, #6a4ccc);
            color: white;
        }

        .btn-users:hover {
            background: linear-gradient(145deg, #9a7dff, #7a5cdc);
            box-shadow: 0 6px 20px rgba(138, 109, 255, 0.4);
        }

        .btn-games {
            background: linear-gradient(145deg, #4ecca3, #3db391);
            color: white;
        }

        .btn-games:hover {
            background: linear-gradient(145deg, #5edcb3, #4ecca3);
            box-shadow: 0 6px 20px rgba(78, 204, 163, 0.4);
        }

        .btn-achievements {
            background: linear-gradient(145deg, #f9c74f, #f8961e);
            color: #1a1a2e;
        }

        .btn-achievements:hover {
            background: linear-gradient(145deg, #ffd76f, #f9c74f);
            box-shadow: 0 6px 20px rgba(248, 150, 30, 0.4);
            color: #1a1a2e;
        }

        .btn-genres {
            background: linear-gradient(145deg, #4361ee, #3a56d4);
            color: white;
        }

        .btn-genres:hover {
            background: linear-gradient(145deg, #5372ff, #4361ee);
            box-shadow: 0 6px 20px rgba(67, 97, 238, 0.4);
        }

        .btn-purchases {
            background: linear-gradient(145deg, #ff6b8b, #e84565);
            color: white;
        }

        .btn-purchases:hover {
            background: linear-gradient(145deg, #ff7b9b, #f85474);
            box-shadow: 0 6px 20px rgba(255, 107, 139, 0.4);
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

        .avatar-section {
            text-align: center;
            margin-bottom: 20px;
        }

        .avatar-section img {
            width: 80px;
            height: 80px;
            border-radius: 50%;
            object-fit: cover;
            border: 2px solid #8a6dff;
        }

        .admin-badge {
            background: linear-gradient(145deg, #ff6b8b, #e84565);
            color: white;
            padding: 5px 15px;
            border-radius: 20px;
            font-size: 0.9em;
            font-weight: bold;
            margin-left: 10px;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h1>👑 Панель администратора 👑</h1>
        <div class="welcome-text">Добро пожаловать, <span style="color: #8a6dff;"><c:out value="${user.login}"/></span>! <span class="admin-badge">ADMIN</span></div>
    </div>

    <div class="admin-card">
        <div class="avatar-section">
            <img src="${user.avatarId != null && user.avatarId != 0 ? '/uploaded/files?id=' += user.avatarId : '/img/default_avatar.jpg'}"
                 alt="Аватар"
                 onerror="this.src='/img/default_avatar.jpg'"/>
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
            <span class="info-label">Уровень:</span>
            <span class="info-value"><c:out value="${user.level}"/></span>
        </div>

        <!-- Сетка из 6 кнопок для админ-панели -->
        <div class="admin-grid">
            <!-- Управление пользователями -->
            <form action="${pageContext.request.contextPath}/admin/user_redactor" method="get">
                <button type="submit" class="btn btn-users">
                    👥 Пользователи
                </button>
            </form>

            <!-- Управление играми -->
            <form action="${pageContext.request.contextPath}/admin/game_redactor" method="get">
                <button type="submit" class="btn btn-games">
                    🎮 Игры
                </button>
            </form>

            <!-- Управление достижениями -->
            <form action="${pageContext.request.contextPath}/admin/achievement_redactor" method="get">
                <button type="submit" class="btn btn-achievements">
                    🏆 Достижения
                </button>
            </form>

            <!-- Управление жанрами -->
            <form action="${pageContext.request.contextPath}/admin/game_genres_redactor" method="get">
                <button type="submit" class="btn btn-genres">
                    📚 Жанры
                </button>
            </form>

            <!-- Управление покупками -->
            <form action="${pageContext.request.contextPath}/admin/purchase_redactor" method="get">
                <button type="submit" class="btn btn-purchases">
                    💰 Покупки
                </button>
            </form>

            <!-- Выход (шестая кнопка) -->
            <form action="${pageContext.request.contextPath}/logout" method="get">
                <button type="submit" class="btn btn-logout">
                    🚪 Выйти
                </button>
            </form>
        </div>
    </div>
</div>
</body>
</html>