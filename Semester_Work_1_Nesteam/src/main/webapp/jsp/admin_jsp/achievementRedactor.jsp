<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Редактор достижений - Админ панель</title>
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

        /* Стили для выпадающего списка */
        select.form-control {
            appearance: none;
            -webkit-appearance: none;
            -moz-appearance: none;
            background-image: url("data:image/svg+xml;charset=UTF-8,%3csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24' fill='white'%3e%3cpath d='M7 10l5 5 5-5z'/%3e%3c/svg%3e");
            background-repeat: no-repeat;
            background-position: right 15px center;
            background-size: 16px;
            padding-right: 45px;
        }

        /* Стили для опций выпадающего списка */
        select.form-control option {
            background: #2d2a4a;
            color: #ffffff;
            padding: 10px;
            border: none;
        }

        /* Стили для плейсхолдеров */
        .form-control::placeholder {
            color: #b19cd9;
            opacity: 0.7;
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

        .achievement-table {
            width: 100%;
            border-collapse: collapse;
            background: rgba(255,255,255,0.05);
        }

        .achievement-table th {
            background: linear-gradient(145deg, #6a4ccc, #5a3cbc);
            color: white;
            padding: 15px;
            text-align: left;
            font-weight: bold;
            border-bottom: 2px solid #8a6dff;
        }

        .achievement-table td {
            padding: 12px 15px;
            border-bottom: 1px solid rgba(255,255,255,0.1);
            color: #e6e6e6;
        }

        .achievement-table tr:hover {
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

        /* Специальные стили для полей ввода чисел */
        input[type="number"].form-control {
            -moz-appearance: textfield;
        }

        input[type="number"].form-control::-webkit-outer-spin-button,
        input[type="number"].form-control::-webkit-inner-spin-button {
            -webkit-appearance: none;
            margin: 0;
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

        /* Стили для выделения обязательных полей */
        .form-control:required {
            border-left: 3px solid #8a6dff;
        }
    </style>
</head>
<body>
<a href="${pageContext.request.contextPath}/admin/admin_menu" class="menu-btn">📋 Админ меню</a>
<div class="container">
    <!-- Заголовок страницы -->
    <div class="header">
        <h1>🎮 Редактор достижений</h1>
        <p>Управление достижениями игр - создание и удаление</p>
    </div>

    <!-- Отображение уведомлений -->
    <c:if test="${not empty param.success}">
        <div class="alert alert-success">
            <c:choose>
                <c:when test="${param.success == 'created'}">✅ Достижение успешно создано!</c:when>
                <c:when test="${param.success == 'deleted'}">✅ Достижение успешно удалено!</c:when>
            </c:choose>
        </div>
    </c:if>

    <c:if test="${not empty param.error}">
        <div class="alert alert-error">
            <c:choose>
                <c:when test="${param.error == 'create_failed'}">❌ Ошибка при создании достижения!</c:when>
                <c:when test="${param.error == 'delete_failed'}">❌ Ошибка при удалении достижения!</c:when>
                <c:when test="${param.error == 'invalid_input'}">❌ Неверные данные для создания достижения!</c:when>
                <c:when test="${param.error == 'invalid_id'}">❌ Неверный ID достижения!</c:when>
            </c:choose>
        </div>
    </c:if>

    <!-- Сетка с формами создания и удаления -->
    <div class="forms-grid">
        <!-- Форма создания достижения -->
        <div class="card">
            <h2 class="card-title">➕ Создать новое достижение</h2>
            <form action="${pageContext.request.contextPath}/admin/achievement_redactor" method="post">
                <input type="hidden" name="action" value="create">

                <div class="form-group">
                    <label class="form-label" for="gameId">Игра:</label>
                    <select class="form-control" id="gameId" name="gameId" required>
                        <option value="">-- Выберите игру --</option>
                        <c:forEach var="game" items="${games}">
                            <option value="${game.id}">${game.name} (ID: ${game.id})</option>
                        </c:forEach>
                    </select>
                    <div class="form-hint">Выберите игру из списка доступных</div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="name">Название достижения:</label>
                    <input type="text" class="form-control" id="name" name="name"
                           placeholder="Введите название достижения" required maxlength="100">
                    <div class="form-hint">Максимум 100 символов</div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="experience">Количество опыта:</label>
                    <input type="number" class="form-control" id="experience" name="experience"
                           placeholder="от 100 до 1000" min="100" max="1000" required>
                    <div class="form-hint">Допустимый диапазон: 100-1000 очков опыта</div>
                </div>

                <button type="submit" class="btn btn-create">🎯 Создать достижение</button>
            </form>
        </div>

        <!-- Форма удаления достижения -->
        <div class="card">
            <h2 class="card-title">🗑️ Удалить достижение</h2>
            <form action="${pageContext.request.contextPath}/admin/achievement_redactor" method="post">
                <input type="hidden" name="action" value="delete">

                <div class="form-group">
                    <label class="form-label" for="achievementId">ID достижения:</label>
                    <input type="number" class="form-control" id="achievementId" name="achievementId"
                           placeholder="Введите ID достижения" required min="1">
                    <div class="form-hint">ID можно посмотреть в таблице ниже</div>
                </div>

                <button type="submit" class="btn btn-delete">❌ Удалить достижение</button>
            </form>
        </div>
    </div>

    <!-- Разделитель секций -->
    <div class="section-divider"></div>

    <!-- Таблица всех достижений -->
    <div class="card">
        <h2 class="card-title">📊 Все достижения</h2>
        <div class="table-container">
            <table class="achievement-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>ID Игры</th>
                    <th>Название</th>
                    <th>Опыт</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${not empty achievements}">
                        <c:forEach var="achievement" items="${achievements}">
                            <tr>
                                <td><strong>${achievement.id}</strong></td>
                                <td>${achievement.game_id}</td>
                                <td>${achievement.name}</td>
                                <td>${achievement.numOfExperience}</td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="4" style="text-align: center; color: #b19cd9;">
                                Нет доступных достижений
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
        <h2 class="card-title">🎲 Все игры</h2>
        <div class="table-container">
            <table class="achievement-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Название</th>
                    <th>Описание</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${not empty games}">
                        <c:forEach var="game" items="${games}">
                            <tr>
                                <td><strong>${game.id}</strong></td>
                                <td>${game.name}</td>
                                <td>${game.description}</td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="3" style="text-align: center; color: #b19cd9;">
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

<!-- JavaScript для улучшения UX -->
<script>
    // Добавляем обработчики событий для улучшения пользовательского опыта
    document.addEventListener('DOMContentLoaded', function() {
        // Подсвечиваем обязательные поля
        const requiredFields = document.querySelectorAll('.form-control:required');
        requiredFields.forEach(field => {
            field.addEventListener('blur', function() {
                if (this.value.trim() === '') {
                    this.style.borderColor = '#ff6b8b';
                } else {
                    this.style.borderColor = '#5d4a9c';
                }
            });
        });

        // Добавляем валидацию для поля опыта
        const experienceField = document.getElementById('experience');
        if (experienceField) {
            experienceField.addEventListener('change', function() {
                const value = parseInt(this.value);
                if (value < 100 || value > 1000) {
                    this.style.borderColor = '#ff6b8b';
                    this.style.boxShadow = '0 0 0 2px rgba(255, 107, 139, 0.3)';
                } else {
                    this.style.borderColor = '#5d4a9c';
                    this.style.boxShadow = 'none';
                }
            });
        }

        // Показываем выбранную игру в выпадающем списке
        const gameSelect = document.getElementById('gameId');
        if (gameSelect) {
            gameSelect.addEventListener('change', function() {
                if (this.value) {
                    this.style.borderColor = '#8a6dff';
                }
            });
        }
    });
</script>
</body>
</html>