<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Редактор связей игр и жанров - Админ панель</title>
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

        /* Стили для жанров */
        .genre-tag {
            display: inline-block;
            background: rgba(138, 109, 255, 0.3);
            color: #d8c3ff;
            padding: 4px 8px;
            border-radius: 12px;
            font-size: 0.8em;
            margin: 2px;
            border: 1px solid #8a6dff;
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

        .no-genres {
            color: #b19cd9;
            font-style: italic;
        }
    </style>
</head>
<body>
<a href="${pageContext.request.contextPath}/admin/admin_menu" class="menu-btn">📋 Админ меню</a>
<div class="container">
    <!-- Заголовок страницы -->
    <div class="header">
        <h1>🎮 Редактор связей игр и жанров</h1>
        <p>Управление жанрами игр - добавление и удаление связей</p>
    </div>

    <!-- Отображение уведомлений -->
    <c:if test="${not empty param.success}">
        <div class="alert alert-success">
            <c:choose>
                <c:when test="${param.success == 'genre_added'}">✅ Жанр успешно добавлен к игре!</c:when>
                <c:when test="${param.success == 'genre_removed'}">✅ Жанр успешно удален из игры!</c:when>
            </c:choose>
        </div>
    </c:if>

    <c:if test="${not empty param.error}">
        <div class="alert alert-error">
            <c:choose>
                <c:when test="${param.error == 'empty_genre'}">❌ Название жанра не может быть пустым!</c:when>
                <c:when test="${param.error == 'genre_not_found'}">❌ Жанр не найден в системе!</c:when>
                <c:when test="${param.error == 'genre_already_added'}">❌ Этот жанр уже добавлен к игре!</c:when>
                <c:when test="${param.error == 'genre_not_linked'}">❌ Этот жанр не связан с данной игрой!</c:when>
                <c:when test="${param.error == 'add_failed'}">❌ Ошибка при добавлении жанра!</c:when>
                <c:when test="${param.error == 'remove_failed'}">❌ Ошибка при удалении жанра!</c:when>
                <c:when test="${param.error == 'invalid_input'}">❌ Неверные данные для операции!</c:when>
            </c:choose>
        </div>
    </c:if>


    <!-- Сетка с формами добавления и удаления жанров -->
    <div class="forms-grid">
        <!-- Форма добавления жанра к игре -->
        <div class="card">
            <h2 class="card-title">➕ Добавить жанр к игре</h2>
            <form action="${pageContext.request.contextPath}/admin/game_genres_redactor" method="post">
                <input type="hidden" name="action" value="add">

                <div class="form-group">
                    <label class="form-label" for="addGameId">ID игры:</label>
                    <input type="number" class="form-control" id="addGameId" name="gameId"
                           placeholder="Введите ID игры" required min="1">
                    <div class="form-hint">ID можно посмотреть в таблице ниже</div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="addGenreName">Название жанра:</label>
                    <input type="text" class="form-control" id="addGenreName" name="genreName"
                           placeholder="Введите название жанра" required maxlength="50">
                    <div class="form-hint">Должен существовать в системе</div>
                </div>

                <button type="submit" class="btn btn-add">🎯 Добавить жанр</button>
            </form>
        </div>

        <!-- Форма удаления жанра из игры -->
        <div class="card">
            <h2 class="card-title">🗑️ Удалить жанр из игры</h2>
            <form action="${pageContext.request.contextPath}/admin/game_genres_redactor" method="post">
                <input type="hidden" name="action" value="remove">

                <div class="form-group">
                    <label class="form-label" for="removeGameId">ID игры:</label>
                    <input type="number" class="form-control" id="removeGameId" name="gameId"
                           placeholder="Введите ID игры" required min="1">
                    <div class="form-hint">ID можно посмотреть в таблице ниже</div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="removeGenreName">Название жанра:</label>
                    <input type="text" class="form-control" id="removeGenreName" name="genreName"
                           placeholder="Введите название жанра" required maxlength="50">
                    <div class="form-hint">Должен быть связан с игрой</div>
                </div>

                <button type="submit" class="btn btn-remove">❌ Удалить жанр</button>
            </form>
        </div>
    </div>

    <!-- Разделитель секций -->
    <div class="section-divider"></div>

    <!-- Таблица всех игр с жанрами -->
    <div class="card">
        <h2 class="card-title">📊 Все игры с жанрами</h2>
        <div class="table-container">
            <table class="game-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Название</th>
                    <th>Жанры</th>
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
                                <td>
                                    <c:set var="gameGenresKey" value="gameGenres_${game.id}" />
                                    <c:set var="gameGenres" value="${requestScope[gameGenresKey]}" />
                                    <c:choose>
                                        <c:when test="${not empty gameGenres}">
                                            <c:forEach var="genre" items="${gameGenres}">
                                                <span class="genre-tag">${genre}</span>
                                            </c:forEach>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="no-genres">Нет жанров</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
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

    <!-- Таблица всех доступных жанров -->
    <div class="card">
        <h2 class="card-title">🎲 Все доступные жанры</h2>
        <div class="table-container">
            <table class="game-table">
                <thead>
                <tr>
                    <th>Название жанра</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${not empty genres}">
                        <c:forEach var="genre" items="${genres}">
                            <tr>
                                <td><span class="genre-tag">${genre}</span></td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td style="text-align: center; color: #b19cd9;">
                                Нет доступных жанров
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