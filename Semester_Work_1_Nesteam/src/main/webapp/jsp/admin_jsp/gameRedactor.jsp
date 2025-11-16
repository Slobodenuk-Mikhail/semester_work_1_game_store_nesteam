<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Редактор игр - Админ панель</title>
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
            max-width: 1200px;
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

        textarea.form-control {
            min-height: 100px;
            resize: vertical;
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

        .btn-create {
            background: linear-gradient(145deg, #8a6dff, #6a4ccc);
            color: white;
        }

        .btn-create:hover {
            background: linear-gradient(145deg, #9a7dff, #7a5cdc);
            box-shadow: 0 5px 15px rgba(138, 109, 255, 0.4);
        }

        .btn-delete {
            background: linear-gradient(145deg, #ff6b8b, #e84565);
            color: white;
        }

        .btn-delete:hover {
            background: linear-gradient(145deg, #ff7b9b, #f85474);
            box-shadow: 0 5px 15px rgba(255, 107, 139, 0.4);
        }

        /* Стили для таблиц */
        .table-container {
            overflow-x: auto;
            border-radius: 10px;
            background: rgba(255,255,255,0.05);
        }

        .game-table {
            width: 100%;
            border-collapse: collapse;
            background: rgba(255,255,255,0.05);
        }

        .game-table th {
            background: linear-gradient(145deg, #6a4ccc, #5a3cbc);
            color: white;
            padding: 15px;
            text-align: left;
            font-weight: bold;
            border-bottom: 2px solid #8a6dff;
        }

        .game-table td {
            padding: 12px 15px;
            border-bottom: 1px solid rgba(255,255,255,0.1);
            color: #e6e6e6;
        }

        .game-table tr:hover {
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

        /* Стили для иконок в таблице */
        .game-id {
            color: #8a6dff;
            font-weight: bold;
        }

        .game-price {
            color: #4ecca3;
            font-weight: bold;
        }

        .game-rating {
            color: #f9c74f;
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

        /* Стили для описания игры в таблице */
        .game-description {
            max-width: 300px;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
        }
    </style>
</head>
<body>
<a href="${pageContext.request.contextPath}/admin/admin_menu" class="menu-btn">📋 Админ меню</a>
<div class="container">
    <!-- Заголовок страницы -->
    <div class="header">
        <h1>🎮 Редактор игр</h1>
        <p>Управление играми в каталоге - создание и удаление</p>
    </div>

    <!-- Отображение уведомлений -->
    <c:if test="${not empty param.success}">
        <div class="alert alert-success">
            <c:choose>
                <c:when test="${param.success == 'created'}">✅ Игра успешно создана!</c:when>
                <c:when test="${param.success == 'deleted'}">✅ Игра успешно удалена!</c:when>
            </c:choose>
        </div>
    </c:if>

    <c:if test="${not empty param.error}">
        <div class="alert alert-error">
            <c:choose>
                <c:when test="${param.error == 'empty_name'}">❌ Название игры не может быть пустым!</c:when>
                <c:when test="${param.error == 'empty_description'}">❌ Описание игры не может быть пустым!</c:when>
                <c:when test="${param.error == 'invalid_price'}">❌ Цена не может быть отрицательной!</c:when>
                <c:when test="${param.error == 'create_failed'}">❌ Ошибка при создании игры!</c:when>
                <c:when test="${param.error == 'delete_failed'}">❌ Ошибка при удалении игры!</c:when>
                <c:when test="${param.error == 'invalid_input'}">❌ Неверные данные для создания игры!</c:when>
                <c:when test="${param.error == 'invalid_id'}">❌ Неверный ID игры!</c:when>
            </c:choose>
        </div>
    </c:if>

    <!-- Сетка с формами создания и удаления -->
    <div class="forms-grid">
        <!-- Форма создания игры -->
        <div class="card">
            <h2 class="card-title">➕ Создать новую игру</h2>
            <form action="${pageContext.request.contextPath}/admin/game_redactor" method="post">
                <input type="hidden" name="action" value="create">

                <div class="form-group">
                    <label class="form-label" for="name">Название игры:</label>
                    <input type="text" class="form-control" id="name" name="name"
                           placeholder="Введите название игры" required maxlength="100">
                    <div class="form-hint">Максимум 100 символов</div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="description">Описание игры:</label>
                    <textarea class="form-control" id="description" name="description"
                              placeholder="Введите описание игры" required maxlength="500"></textarea>
                    <div class="form-hint">Максимум 500 символов</div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="price">Цена ($):</label>
                    <input type="number" class="form-control" id="price" name="price"
                           placeholder="0.00" min="0" step="0.01" required>
                    <div class="form-hint">Цена не может быть отрицательной</div>
                </div>

                <button type="submit" class="btn btn-create">🎮 Создать игру</button>
            </form>
        </div>

        <!-- Форма удаления игры -->
        <div class="card">
            <h2 class="card-title">🗑️ Удалить игру</h2>
            <form action="${pageContext.request.contextPath}/admin/game_redactor" method="post">
                <input type="hidden" name="action" value="delete">

                <div class="form-group">
                    <label class="form-label" for="gameId">ID игры:</label>
                    <input type="number" class="form-control" id="gameId" name="gameId"
                           placeholder="Введите ID игры" required min="1">
                    <div class="form-hint">ID можно посмотреть в таблице ниже</div>
                </div>

                <button type="submit" class="btn btn-delete">❌ Удалить игру</button>
            </form>
        </div>
    </div>

    <!-- Разделитель секций -->
    <div class="section-divider"></div>

    <!-- Таблица всех игр -->
    <div class="card">
        <h2 class="card-title">📊 Все игры</h2>
        <div class="table-container">
            <table class="game-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Название</th>
                    <th>Описание</th>
                    <th>Рейтинг</th>
                    <th>Цена</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${not empty games}">
                        <c:forEach var="game" items="${games}">
                            <tr>
                                <td><strong class="game-id">${game.id}</strong></td>
                                <td>${game.name}</td>
                                <td class="game-description" title="${game.description}">${game.description}</td>
                                <td class="game-rating">${game.rating} ⭐</td>
                                <td class="game-price">${game.price} $</td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="5" style="text-align: center; color: #b19cd9;">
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