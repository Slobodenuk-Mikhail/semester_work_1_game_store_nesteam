<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>${game.name}</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #1a1a2e;
            color: #fff;
            margin: 0;
            padding: 20px;
        }
        .game-details {
            max-width: 800px;
            margin: 0 auto;
            background: linear-gradient(145deg, #16213e, #0f3460);
            border-radius: 15px;
            padding: 30px;
            border: 1px solid #2d4059;
        }
        .game-header {
            display: flex;
            gap: 30px;
            margin-bottom: 30px;
        }
        .game-image {
            width: 300px;
            height: 400px;
            object-fit: cover;
            border-radius: 10px;
        }
        .game-info {
            flex: 1;
        }
        .game-title {
            font-size: 2em;
            color: #e94560;
            margin-bottom: 15px;
        }
        .game-description {
            line-height: 1.6;
            margin-bottom: 20px;
            color: #ccc;
        }
        .game-meta {
            display: flex;
            flex-direction: column;
            gap: 15px;
            margin-bottom: 20px;
        }
        .meta-row {
            display: flex;
            gap: 15px;
            flex-wrap: wrap;
        }
        .meta-item {
            background: #2d4059;
            padding: 10px 15px;
            border-radius: 10px;
            display: flex;
            align-items: center;
            gap: 5px;
        }
        .genres-container {
            display: flex;
            flex-wrap: wrap;
            gap: 8px;
            align-items: center;
        }
        .genre-tag {
            background: linear-gradient(145deg, #e94560, #c73550);
            padding: 6px 12px;
            border-radius: 20px;
            font-size: 0.9em;
            color: white;
        }
        .game-price {
            font-size: 1.5em;
            font-weight: bold;
            color: #4ecca3;
            margin-top: 10px;
        }
        .action-buttons {
            margin-top: 30px;
            display: flex;
            gap: 15px;
        }
        .btn {
            padding: 12px 25px;
            border: none;
            border-radius: 8px;
            font-size: 1em;
            cursor: pointer;
            text-decoration: none;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            gap: 8px;
            transition: all 0.3s ease;
            font-weight: 600;
        }
        .btn-play {
            background: linear-gradient(145deg, #4ecca3, #3db391);
            color: white;
            box-shadow: 0 4px 15px rgba(78, 204, 163, 0.3);
        }
        .btn-feedback:hover {
            background: linear-gradient(145deg, #ffd76f, #f9c74f);
            box-shadow: 0 6px 20px rgba(248, 150, 30, 0.4);
            color: #1a1a2e;
        }
        .btn-feedback {
            background: linear-gradient(145deg, #f9c74f, #f8961e);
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
        .btn-buy {
            background: linear-gradient(145deg, #e94560, #d43550);
            color: white;
            box-shadow: 0 4px 15px rgba(233, 69, 96, 0.3);
        }
        .btn-back {
            background: linear-gradient(145deg, #2d4059, #1f2d3d);
            color: #ccc;
            border: 1px solid #3d5066;
        }
        .btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.4);
            opacity: 0.95;
        }
        .btn:active {
            transform: translateY(-1px);
        }


        .feedback-section {
            margin-top: 30px;
            padding: 20px;
            background: #2d4059;
            border-radius: 10px;
            border-left: 4px solid #4ecca3;
        }
        .feedback-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 15px;
        }
        .feedback-title {
            font-size: 1.2em;
            color: #4ecca3;
            margin: 0;
        }
        .feedback-rating {
            display: flex;
            align-items: center;
            gap: 5px;
            background: rgba(78, 204, 163, 0.2);
            padding: 5px 10px;
            border-radius: 20px;
        }
        .feedback-text {
            line-height: 1.6;
            color: #e0e0e0;
            background: rgba(255, 255, 255, 0.05);
            padding: 15px;
            border-radius: 8px;
            border: 1px solid #3d5066;
        }
        .feedback-date {
            margin-top: 10px;
            font-size: 0.9em;
            color: #888;
            text-align: right;
        }
        .no-feedback {
            text-align: center;
            color: #888;
            font-style: italic;
            padding: 20px;
        }
    </style>
</head>
<body>

<div class="game-details">
    <div class="game-header">
        <div class="game-info">
            <h1 class="game-title">${game.name}</h1>
            <div class="game-description">${game.description}</div>
            <div class="game-meta">
                <div class="meta-row">
                    <div class="meta-item">⭐ Рейтинг: ${game.rating}</div>
                </div>
                <div class="meta-item">
                    🎮 Жанры:
                    <div class="genres-container">
                        <c:forEach var="genre" items="${genres}">
                            <span class="genre-tag">${genre}</span>
                        </c:forEach>
                    </div>
                </div>
            </div>
            <div class="game-price">
                <c:choose>
                    <c:when test="${(game.price eq 0 or game.price eq 0.00) and !gameIsBought}">Бесплатно</c:when>
                    <c:when test="${!gameIsBought}">${game.price} $</c:when>
                    <c:otherwise>В библиотеке</c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>

    <c:choose>
        <c:when test="${gameIsBought}">
            <c:choose>
                <c:when test="${feedbackExist}">
                    <div class="feedback-section">
                        <div class="feedback-header">
                            <h3 class="feedback-title">Ваш отзыв</h3>
                            <div class="feedback-rating">
                                ⭐ ${feedback.mark}/5
                            </div>
                        </div>
                        <div class="feedback-text">
                                ${feedback.text}
                        </div>
                    </div>
                    <div class="action-buttons">
                        <a href="/user_menu" class="btn btn-play">🎮 Играть</a>
                        <a href="/update_feedback" class="btn btn-feedback">📝 Редактировать отзыв</a>
                        <a href="/games_achievement" class="btn btn-achievement">🏆 Достижения</a>
                        <a href="/user_library" class="btn btn-back">← Назад в библиотеку</a>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="action-buttons">
                        <a href="/user_menu" class="btn btn-play">🎮 Играть</a>
                        <a href="/create_feedback" class="btn btn-feedback">📝 Написать отзыв</a>
                        <a href="/games_achievement" class="btn btn-achievement">🏆 Достижения</a>
                        <a href="/user_library" class="btn btn-back">← Назад в библиотеку</a>
                    </div>
                </c:otherwise>
            </c:choose>
        </c:when>
        <c:otherwise>
            <div class="action-buttons">
                <a href="/purchase" class="btn btn-buy">🛒 Купить</a>
                <a href="/games_achievement" class="btn btn-achievement">🏆 Достижения</a>
                <a href="/game_catalog" class="btn btn-back">← Назад к каталогу</a>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>