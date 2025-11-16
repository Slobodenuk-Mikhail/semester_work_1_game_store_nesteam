<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Редактор покупок - Админ панель</title>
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
            max-width: 1400px;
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

        .header p {
            color: #d8c3ff;
            font-size: 1.1em;
        }

        /* Стили для карточек */
        .card {
            background: linear-gradient(145deg, #3d2a7a, #2a1d52);
            border-radius: 15px;
            padding: 25px;
            margin-bottom: 30px;
            border: 1px solid #4a378c;
            box-shadow: 0 8px 25px rgba(0,0,0,0.3);
        }

        .card-title {
            color: #c9b6ff;
            font-size: 1.4em;
            margin-bottom: 20px;
            padding-bottom: 10px;
            border-bottom: 2px solid #6a4ccc;
        }

        /* Стили для форм */
        .form-group {
            margin-bottom: 20px;
        }

        .form-label {
            display: block;
            margin-bottom: 8px;
            color: #d8c3ff;
            font-weight: bold;
        }

        .form-control {
            width: 100%;
            padding: 12px 15px;
            border: 1px solid #5d4a9c;
            border-radius: 8px;
            background: rgba(45, 42, 74, 0.8);
            color: #ffffff;
            font-size: 1em;
            transition: all 0.3s ease;
        }

        .form-control:focus {
            outline: none;
            border-color: #8a6dff;
            background: rgba(45, 42, 74, 0.9);
            box-shadow: 0 0 0 2px rgba(138, 109, 255, 0.3);
        }

        /* Стили для кнопок */
        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            gap: 8px;
            padding: 12px 25px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-size: 1em;
            font-weight: bold;
            transition: all 0.3s ease;
            text-decoration: none;
        }

        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0,0,0,0.4);
        }

        .btn-add {
            background: linear-gradient(145deg, #8a6dff, #6a4ccc);
            color: white;
        }

        .btn-add:hover {
            background: linear-gradient(145deg, #9a7dff, #7a5cdc);
            box-shadow: 0 5px 15px rgba(138, 109, 255, 0.4);
        }

        .btn-remove {
            background: linear-gradient(145deg, #ff6b8b, #e84565);
            color: white;
        }

        .btn-remove:hover {
            background: linear-gradient(145deg, #ff7b9b, #f85474);
            box-shadow: 0 5px 15px rgba(255, 107, 139, 0.4);
        }

        /* Стили для таблиц */
        .table-container {
            overflow-x: auto;
            border-radius: 10px;
            background: rgba(255,255,255,0.05);
            margin-bottom: 30px;
        }

        .data-table {
            width: 100%;
            border-collapse: collapse;
            background: rgba(255,255,255,0.05);
        }

        .data-table th {
            background: linear-gradient(145deg, #6a4ccc, #5a3cbc);
            color: white;
            padding: 15px;
            text-align: left;
            font-weight: bold;
            border-bottom: 2px solid #8a6dff;
        }

        .data-table td {
            padding: 12px 15px;
            border-bottom: 1px solid rgba(255,255,255,0.1);
            color: #e6e6e6;
        }

        .data-table tr:hover {
            background: rgba(138, 109, 255, 0.1);
        }

        /* Стили для уведомлений */
        .alert {
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 20px;
            border: 1px solid transparent;
        }

        .alert-success {
            background: rgba(76, 175, 80, 0.2);
            border-color: #4caf50;
            color: #a5d6a7;
        }

        .alert-error {
            background: rgba(244, 67, 54, 0.2);
            border-color: #f44336;
            color: #ffabab;
        }

        /* Сетка для расположения форм */
        .forms-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 30px;
            margin-bottom: 40px;
        }

        @media (max-width: 768px) {
            .forms-grid {
                grid-template-columns: 1fr;
            }
        }

        /* Стили для подсказок */
        .form-hint {
            font-size: 0.85em;
            color: #b19cd9;
            margin-top: 5px;
        }

        /* Стили для разделителя */
        .section-divider {
            height: 2px;
            background: linear-gradient(90deg, transparent, #6a4ccc, transparent);
            margin: 30px 0;
        }

        /* Стили для ID */
        .id-badge {
            color: #8a6dff;
            font-weight: bold;
        }

        .date-badge {
            color: #4ecca3;
            font-weight: bold;
        }

        .menu-btn {
            position: absolute;
            top: 20px;
            right: 20px;
            background: linear-gradient(145deg, #6a4ccc, #5a3cbc);
            color: white;
            padding: 10px 20px;
            border-radius: 8px;
            text-decoration: none;
            font-weight: bold;
            transition: all 0.3s ease;
            border: 1px solid #8a6dff;
        }

        .menu-btn:hover {
            background: linear-gradient(145deg, #7a5cdc, #6a4ccc);
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(138, 109, 255, 0.4);
        }

        /* Стили для действий */
        .action-cell {
            text-align: center;
        }
    </style>
</head>
<body>
<a href="${pageContext.request.contextPath}/admin/admin_menu" class="menu-btn">📋 Админ меню</a>
<div class="container">
    <!-- Заголовок страницы -->
    <div class="header">
        <h1>🛒 Редактор покупок</h1>
        <p>Управление покупками пользователей - добавление и удаление</p>
    </div>
    <!-- Отображение уведомлений -->
    <c:if test="${not empty param.success}">
        <div class="alert alert-success">
            <c:choose>
                <c:when test="${param.success == 'purchase_added'}">✅ Покупка успешно добавлена!</c:when>
                <c:when test="${param.success == 'purchase_deleted'}">✅ Покупка успешно удалена!</c:when>
            </c:choose>
        </div>
    </c:if>

    <c:if test="${not empty param.error}">
        <div class="alert alert-error">
            <c:choose>
                <c:when test="${param.error == 'invalid_input'}">❌ Неверные данные для операции!</c:when>
                <c:when test="${param.error == 'user_not_found'}">❌ Пользователь не найден!</c:when>
                <c:when test="${param.error == 'game_not_found'}">❌ Игра не найдена!</c:when>
                <c:when test="${param.error == 'purchase_already_exists'}">❌ Эта покупка уже существует!</c:when>
                <c:when test="${param.error == 'purchase_not_found'}">❌ Покупка не найдена!</c:when>
                <c:when test="${param.error == 'add_failed'}">❌ Ошибка при добавлении покупки!</c:when>
                <c:when test="${param.error == 'delete_failed'}">❌ Ошибка при удалении покупки!</c:when>
            </c:choose>
        </div>
    </c:if>


    <!-- Сетка с формами добавления и удаления покупок -->
    <div class="forms-grid">
        <!-- Форма добавления покупки -->
        <div class="card">
            <h2 class="card-title">➕ Добавить покупку</h2>
            <form action="${pageContext.request.contextPath}/admin/purchase_redactor" method="post">
                <input type="hidden" name="action" value="add">

                <div class="form-group">
                    <label class="form-label" for="userId">ID пользователя:</label>
                    <input type="number" class="form-control" id="userId" name="userId"
                           placeholder="Введите ID пользователя" required min="1">
                    <div class="form-hint">ID можно посмотреть в таблице пользователей ниже</div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="gameId">ID игры:</label>
                    <input type="number" class="form-control" id="gameId" name="gameId"
                           placeholder="Введите ID игры" required min="1">
                    <div class="form-hint">ID можно посмотреть в таблице игр ниже</div>
                </div>

                <button type="submit" class="btn btn-add">🛒 Добавить покупку</button>
            </form>
        </div>

        <!-- Форма удаления покупки -->
        <div class="card">
            <h2 class="card-title">🗑️ Удалить покупку</h2>
            <form action="${pageContext.request.contextPath}/admin/purchase_redactor" method="post">
                <input type="hidden" name="action" value="delete">

                <div class="form-group">
                    <label class="form-label" for="purchaseId">ID покупки:</label>
                    <input type="number" class="form-control" id="purchaseId" name="purchaseId"
                           placeholder="Введите ID покупки" required min="1">
                    <div class="form-hint">ID можно посмотреть в таблице покупок ниже</div>
                </div>

                <button type="submit" class="btn btn-remove">❌ Удалить покупку</button>
            </form>
        </div>
    </div>

    <!-- Разделитель секций -->
    <div class="section-divider"></div>

    <!-- Таблица всех покупок -->
    <div class="card">
        <h2 class="card-title">📋 Все покупки</h2>
        <div class="table-container">
            <table class="data-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>ID пользователя</th>
                    <th>ID игры</th>
                    <th>Дата покупки</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${not empty purchases}">
                        <c:forEach var="purchase" items="${purchases}">
                            <tr>
                                <td><strong class="id-badge">${purchase.id}</strong></td>
                                <td>${purchase.user_id}</td>
                                <td>${purchase.game_id}</td>
                                <td class="date-badge">
                                    <c:choose>
                                        <c:when test="${not empty purchase.date}">
                                            ${purchase.date}
                                        </c:when>
                                        <c:otherwise>
                                            <span style="color: #b19cd9; font-style: italic;">Не установлена</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="4" style="text-align: center; color: #b19cd9;">
                                Нет доступных покупок
                            </td>
                        </tr>
                    </c:otherwise>
                </c:choose>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Таблица всех пользователей -->
    <div class="card">
        <h2 class="card-title">👥 Все пользователи</h2>
        <div class="table-container">
            <table class="data-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Имя пользователя</th>
                    <th>Email</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${not empty users}">
                        <c:forEach var="user" items="${users}">
                            <tr>
                                <td><strong class="id-badge">${user.id}</strong></td>
                                <td>${user.login}</td>
                                <td>${user.email}</td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="3" style="text-align: center; color: #b19cd9;">
                                Нет доступных пользователей
                            </td>
                        </tr>
                    </c:otherwise>
                </c:choose>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Таблица всех игр -->
    <div class="card">
        <h2 class="card-title">🎮 Все игры</h2>
        <div class="table-container">
            <table class="data-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Название</th>
                    <th>Цена</th>
                    <th>Рейтинг</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${not empty games}">
                        <c:forEach var="game" items="${games}">
                            <tr>
                                <td><strong class="id-badge">${game.id}</strong></td>
                                <td>${game.name}</td>
                                <td>${game.price} $</td>
                                <td>${game.rating} ⭐</td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="4" style="text-align: center; color: #b19cd9;">
                                Нет доступных игр
                            </td>
                        </tr>
                    </c:otherwise>
                </c:choose>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>