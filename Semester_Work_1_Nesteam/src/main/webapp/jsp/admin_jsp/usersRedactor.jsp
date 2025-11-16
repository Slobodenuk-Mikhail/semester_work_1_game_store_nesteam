<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Редактор пользователей - Админ панель</title>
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

        .user-table {
            width: 100%;
            border-collapse: collapse;
            background: rgba(255,255,255,0.05);
        }

        .user-table th {
            background: linear-gradient(145deg, #6a4ccc, #5a3cbc);
            color: white;
            padding: 15px;
            text-align: left;
            font-weight: bold;
            border-bottom: 2px solid #8a6dff;
        }

        .user-table td {
            padding: 12px 15px;
            border-bottom: 1px solid rgba(255,255,255,0.1);
            color: #e6e6e6;
        }

        .user-table tr:hover {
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

        /* Стили для иконок в таблице */
        .user-id {
            color: #8a6dff;
            font-weight: bold;
        }

        .user-balance {
            color: #4ecca3;
            font-weight: bold;
        }

        .user-level {
            color: #f9c74f;
            font-weight: bold;
        }
    </style>
</head>
<body>
<a href="${pageContext.request.contextPath}/admin/admin_menu" class="menu-btn">📋 Админ меню</a>
<div class="container">
    <div class="header">
        <h1>👥 Редактор пользователей</h1>
        <p>Управление пользователями системы - создание и удаление</p>
    </div>

    <div id="ajaxAlert" style="display: none;"></div>

    <c:if test="${not empty param.success}">
        <div class="alert alert-success">
            <c:choose>
                <c:when test="${param.success == 'created'}">✅ Пользователь успешно создан!</c:when>
                <c:when test="${param.success == 'deleted'}">✅ Пользователь успешно удален!</c:when>
            </c:choose>
        </div>
    </c:if>

    <c:if test="${not empty param.error}">
        <div class="alert alert-error">
        </div>
    </c:if>

    <div class="forms-grid">
        <div class="card">
            <h2 class="card-title">➕ Создать нового пользователя</h2>
            <form id="createUserForm">
                <div class="form-group">
                    <label class="form-label" for="login">Логин:</label>
                    <input type="text" class="form-control" id="login" name="login"
                           placeholder="Введите логин пользователя" required>
                    <div class="form-hint">Обязательное поле</div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="email">Email:</label>
                    <input type="email" class="form-control" id="email" name="email"
                           placeholder="Введите email пользователя" required>
                    <div class="form-hint">Должен быть в формате example@domain.com</div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="password">Пароль:</label>
                    <input type="password" class="form-control" id="password" name="password"
                           placeholder="Введите пароль" required>
                    <div class="form-hint">Минимум 6 символов</div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="confirmPassword">Подтверждение пароля:</label>
                    <input type="password" class="form-control" id="confirmPassword" name="confirmPassword"
                           placeholder="Повторите пароль" required>
                    <div class="form-hint">Пароли должны совпадать</div>
                </div>

                <button type="button" class="btn btn-create" onclick="createUser()">👤 Создать пользователя</button>
            </form>
        </div>

        <div class="card">
            <h2 class="card-title">🗑️ Удалить пользователя</h2>
            <form action="${pageContext.request.contextPath}/admin/user_redactor" method="post">
                <input type="hidden" name="action" value="delete">
                <div class="form-group">
                    <label class="form-label" for="userId">ID пользователя:</label>
                    <input type="number" class="form-control" id="userId" name="userId"
                           placeholder="Введите ID пользователя" required min="1">
                    <div class="form-hint">ID можно посмотреть в таблице ниже</div>
                </div>
                <button type="submit" class="btn btn-delete">❌ Удалить пользователя</button>
            </form>
        </div>
    </div>

    <div class="section-divider"></div>

    <div class="card">
        <h2 class="card-title">📊 Все пользователи</h2>
        <div class="table-container">
            <table class="user-table" id="usersTable">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Логин</th>
                    <th>Email</th>
                    <th>Баланс</th>
                    <th>Уровень</th>
                </tr>
                </thead>
                <tbody id="usersTableBody">
                <c:choose>
                    <c:when test="${not empty users}">
                        <c:forEach var="user" items="${users}">
                            <tr>
                                <td><strong class="user-id">${user.id}</strong></td>
                                <td>${user.login}</td>
                                <td>${user.email}</td>
                                <td class="user-balance">${user.balance} $</td>
                                <td class="user-level">${user.level}</td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="5" style="text-align: center; color: #b19cd9;">
                                Нет зарегистрированных пользователей
                            </td>
                        </tr>
                    </c:otherwise>
                </c:choose>
                </tbody>
            </table>
        </div>
    </div>
</div>
<script>
    if (typeof jQuery === 'undefined') {
        console.error('jQuery не загружен!');
        document.write('<script src="https://code.jquery.com/jquery-3.6.0.min.js"><\/script>');
    }
</script>
<script>

    console.log('JavaScript загружен');


    function createUser() {
        console.log('Функция createUser вызвана');

        const formData = {
            login: $('#login').val(),
            email: $('#email').val(),
            hashPassword: $('#password').val()
        };

        console.log('Данные формы:', formData);

        // Валидация на клиенте
        if (!validateForm(formData)) {
            console.log('Валидация не пройдена');
            return;
        }

        console.log('Валидация пройдена, отправляем запрос');

        // Показываем индикатор загрузки
        const submitButton = $('.btn-create');
        const originalText = submitButton.text();
        submitButton.text('Создание...').prop('disabled', true);

        // Отправляем AJAX запрос
        $.ajax({
            type: "POST",
            url: "${pageContext.request.contextPath}/admin/ajax/users",
            data: JSON.stringify(formData),
            success: function(response) {
                console.log('✅ Успешный ответ от сервера:', response);
                renderTable(response, $('#usersTableBody'));
                showAlert('✅ Пользователь успешно создан!', 'success');
                clearForm();
            },
            error: function(xhr, status, error) {
                console.error('❌ Ошибка AJAX:', {
                    status: xhr.status,
                    statusText: xhr.statusText,
                    responseText: xhr.responseText,
                    error: error
                });

                if (xhr.status === 400) {
                    showAlert('❌ Ошибка: Пользователь с таким логином или email уже существует!', 'error');
                } else if (xhr.status === 404) {
                    showAlert('❌ Ошибка: Сервер не найден. Проверьте URL.', 'error');
                } else if (xhr.status === 405) {
                    showAlert('❌ Ошибка: Метод не поддерживается.', 'error');
                } else if (xhr.status === 500) {
                    showAlert('❌ Ошибка сервера: ' + xhr.responseText, 'error');
                } else {
                    showAlert('❌ Ошибка при создании пользователя: ' + error, 'error');
                }
            },
            complete: function() {
                console.log('Запрос завершен');
                // Восстанавливаем кнопку
                submitButton.text(originalText).prop('disabled', false);
            },
            dataType: "json",
            contentType: "application/json"
        });
    }

    /**
     * Валидация формы на клиенте
     */
    function validateForm(formData) {
        console.log('Начало валидации');

        if (!formData.login || formData.login.trim() === '') {
            console.log('Ошибка: пустой логин');
            showAlert('❌ Логин не может быть пустым!', 'error');
            $('#login').focus();
            return false;
        }

        if (!formData.email || !isValidEmail(formData.email)) {
            console.log('Ошибка: невалидный email', formData.email);
            showAlert('❌ Неверный формат email!', 'error');
            $('#email').focus();
            return false;
        }

        if (!formData.hashPassword || formData.hashPassword.length < 6) {
            console.log('Ошибка: короткий пароль');
            showAlert('❌ Пароль должен содержать минимум 6 символов!', 'error');
            $('#password').focus();
            return false;
        }

        // Проверка подтверждения пароля
        if (formData.hashPassword !== $('#confirmPassword').val()) {
            console.log('Ошибка: пароли не совпадают');
            showAlert('❌ Пароли не совпадают!', 'error');
            $('#confirmPassword').focus();
            return false;
        }

        console.log('Валидация успешно пройдена');
        return true;
    }

    /**
     * Проверка email на клиенте
     */
    function isValidEmail(email) {
        const emailRegex = /^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;
        return emailRegex.test(email);
    }

    /**
     * Функция для рендеринга таблицы пользователей
     */
    function renderTable(users, tableBody) {
        console.log('Рендеринг таблицы с пользователями:', users);

        let innerHtml = '';

        if (users && users.length > 0) {
            for (let i = 0; i < users.length; i++) {
                innerHtml += '<tr>';
                innerHtml += '<td><strong class="user-id">' + (users[i].id || 'N/A') + '</strong></td>';
                innerHtml += '<td>' + (users[i].login || '') + '</td>';
                innerHtml += '<td>' + (users[i].email || '') + '</td>';
                innerHtml += '<td class="user-balance">' + (users[i].balance || '0') + ' $</td>';
                innerHtml += '<td class="user-level">' + (users[i].level || '1') + '</td>';
                innerHtml += '</tr>';
            }
        } else {
            innerHtml = '<tr><td colspan="5" style="text-align: center; color: #b19cd9;">Нет зарегистрированных пользователей</td></tr>';
        }

        tableBody.html(innerHtml);
        console.log('Таблица обновлена');
    }

    /**
     * Показ уведомлений
     */
    function showAlert(message, type) {
        console.log('Показ уведомления:', message, type);

        const alertDiv = $('#ajaxAlert');
        alertDiv.removeClass('alert-success alert-error')
            .addClass('alert alert-' + (type === 'success' ? 'success' : 'error'))
            .html(message)
            .show();

        setTimeout(function() {
            alertDiv.fadeOut();
        }, 5000);
    }

    /**
     * Очистка формы после успешного создания
     */
    function clearForm() {
        console.log('Очистка формы');
        $('#createUserForm')[0].reset();
    }

    /**
     * Обработка нажатия Enter в форме
     */
    $('#createUserForm input').keypress(function(e) {
        if (e.which === 13) {
            console.log('Нажата клавиша Enter');
            createUser();
            return false;
        }
    });

    // Тестируем загрузку страницы и доступность элементов
    $(document).ready(function() {
        console.log('✅ Документ готов');
        console.log('✅ jQuery загружен:', typeof $ !== 'undefined');
        console.log('✅ Кнопка найдена:', $('.btn-create').length > 0);
        console.log('✅ Форма найдена:', $('#createUserForm').length > 0);
        console.log('✅ URL сервлета:', "${pageContext.request.contextPath}/admin/ajax/users");

        // Проверяем, что функция создана
        console.log('✅ Функция createUser:', typeof createUser);

        // Тестируем GET запрос
        $.ajax({
            type: "GET",
            url: "${pageContext.request.contextPath}/admin/ajax/users",
            success: function(response) {
                console.log('✅ GET запрос успешен:', response);
            },
            error: function(xhr, status, error) {
                console.error('❌ GET запрос не удался:', error);
            }
        });
    });

    // Добавляем обработчик события для кнопки (на всякий случай)
    $(document).on('click', '.btn-create', function() {
        console.log('Кнопка нажата через обработчик событий');
        createUser();
    });
</script>
</body>
</html>