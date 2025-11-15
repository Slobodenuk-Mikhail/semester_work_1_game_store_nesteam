<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Оформление покупки</title>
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
            max-width: 600px;
            width: 100%;
        }
        .header {
            text-align: center;
            margin-bottom: 35px;
        }
        .header h1 {
            color: #e94560;
            font-size: 2.5em;
            margin-bottom: 10px;
        }
        .purchase-card {
            background: linear-gradient(145deg, #16213e, #0f3460);
            border-radius: 20px;
            padding: 40px;
            border: 1px solid #2d4059;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
        }
        .purchase-info {
            display: grid;
            gap: 20px;
            margin-bottom: 30px;
        }
        .info-section {
            background: rgba(45, 64, 89, 0.3);
            padding: 20px;
            border-radius: 15px;
            border: 1px solid #2d4059;
        }
        .info-section h3 {
            color: #e94560;
            margin-bottom: 15px;
            font-size: 1.3em;
        }
        .info-item {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 10px 0;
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
        .game-price {
            font-size: 1.5em;
            color: #4ecca3;
            font-weight: bold;
            text-align: center;
            padding: 15px;
            background: rgba(78, 204, 163, 0.1);
            border-radius: 10px;
            margin: 20px 0;
        }
        .btn-group {
            display: grid;
            gap: 15px;
            margin-top: 30px;
        }
        .btn {
            background: linear-gradient(145deg, #4ecca3, #3db993);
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
            box-shadow: 0 4px 15px rgba(78, 204, 163, 0.3);
        }
        .btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 6px 20px rgba(78, 204, 163, 0.4);
            background: linear-gradient(145deg, #5edcb3, #4ecca3);
        }
        .btn-cancel {
            background: linear-gradient(145deg, #e94560, #c73550);
        }
        .btn-cancel:hover {
            background: linear-gradient(145deg, #ff5570, #e94560);
            box-shadow: 0 6px 20px rgba(233, 69, 96, 0.4);
        }
        .free-badge {
            background: linear-gradient(145deg, #4ecca3, #3db993);
            color: white;
            padding: 10px 20px;
            border-radius: 25px;
            font-weight: bold;
            font-size: 1.2em;
            text-align: center;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h1>🤝 Оформление покупки 🤝</h1>
        <p>Подтвердите данные для завершения покупки</p>
    </div>

    <div class="purchase-card">
        <div class="purchase-info">
            <div class="info-section">
                <h3>👤 Информация о покупателе 👤</h3>
                <div class="info-item">
                    <span class="info-label">Логин:</span>
                    <span class="info-value">${user.login}</span>
                </div>
                <div class="info-item">
                    <span class="info-label">Email:</span>
                    <span class="info-value">${user.email}</span>
                </div>
                <div class="info-item">
                    <span class="info-label">Баланс:</span>
                    <span class="info-value">${user.balance} $</span>
                </div>
            </div>

            <div class="info-section">
                <h3>👾 Информация об игре 👾</h3>
                <div class="info-item">
                    <span class="info-label">Название:</span>
                    <span class="info-value">${game.name}</span>
                </div>
                <div class="info-item">
                    <span class="info-label">Рейтинг:</span>
                    <span class="info-value">⭐ ${game.rating}</span>
                </div>
            </div>

            <div class="info-section">
                <h3>Стоимость покупки</h3>
                <c:choose>
                    <c:when test="${game.price eq 0 or game.price eq 0.00}">
                        <div class="free-badge">БЕСПЛАТНО</div>
                    </c:when>
                    <c:otherwise>
                        <div class="game-price">
                                ${game.price} $
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <!-- Кнопки действий -->
        <div class="btn-group">
            <form action="/purchase" method="post">
                <input type="hidden" name="gameId" value="${game.getId()}">
                <input type="hidden" name="userId" value="${user.getId()}">
                <button type="submit" class="btn">
                    Оплатить и приобрести
                </button>
            </form>

            <a href="/game_page?gameId=${game.id}" class="btn btn-cancel">← Вернуться к игре</a>
            <a href="/game_catalog" class="btn btn-cancel">Вернуться в каталог</a>
        </div>
    </div>
</div>
</body>
</html>