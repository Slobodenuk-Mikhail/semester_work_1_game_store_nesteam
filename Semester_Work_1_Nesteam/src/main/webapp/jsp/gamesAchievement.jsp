<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Достижения игры</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #1a1a2e;
            color: #fff;
            margin: 0;
            padding: 20px;
        }
        .achievements-container {
            max-width: 1000px;
            margin: 0 auto;
            background: linear-gradient(145deg, #16213e, #0f3460);
            border-radius: 15px;
            padding: 30px;
            border: 1px solid #2d4059;
        }
        .page-title {
            font-size: 2.5em;
            color: #e94560;
            margin-bottom: 10px;
            text-align: center;
        }
        .game-info {
            text-align: center;
            margin-bottom: 30px;
            color: #4ecca3;
            font-size: 1.2em;
        }
        .achievements-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
            gap: 20px;
            margin-bottom: 30px;
        }
        .achievement-card {
            background: linear-gradient(145deg, #2d4059, #1f2d3d);
            border-radius: 12px;
            padding: 20px;
            border: 1px solid #3d5066;
            transition: all 0.3s ease;
            position: relative;
            overflow: hidden;
        }
        .achievement-card.locked {
            opacity: 0.6;
            background: linear-gradient(145deg, #1a1a2e, #0f0f1a);
        }
        .achievement-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.3);
        }
        .achievement-card:not(.locked):hover {
            border-color: #4ecca3;
        }
        .achievement-header {
            display: flex;
            align-items: center;
            gap: 15px;
            margin-bottom: 15px;
        }
        .achievement-icon {
            width: 50px;
            height: 50px;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 1.5em;
        }
        .achievement-icon.unlocked {
            background: linear-gradient(145deg, #4ecca3, #3db391);
        }
        .achievement-icon.locked {
            background: linear-gradient(145deg, #666, #444);
        }
        .achievement-name {
            font-size: 1.3em;
            color: #4ecca3;
            margin: 0;
            font-weight: 600;
        }
        .achievement-card.locked .achievement-name {
            color: #888;
        }
        .achievement-details {
            margin-bottom: 15px;
        }
        .achievement-exp {
            display: flex;
            align-items: center;
            gap: 5px;
            color: #ffa726;
            font-weight: 600;
        }
        .achievement-card.locked .achievement-exp {
            color: #666;
        }
        .achievement-status {
            position: absolute;
            top: 15px;
            right: 15px;
            padding: 5px 10px;
            border-radius: 15px;
            font-size: 0.8em;
            font-weight: 600;
        }
        .status-unlocked {
            background: rgba(78, 204, 163, 0.2);
            color: #4ecca3;
        }
        .status-locked {
            background: rgba(102, 102, 102, 0.2);
            color: #888;
        }
        .empty-state {
            text-align: center;
            padding: 60px 20px;
            color: #888;
        }
        .empty-icon {
            font-size: 4em;
            margin-bottom: 20px;
            opacity: 0.5;
        }
        .empty-text {
            font-size: 1.2em;
            margin-bottom: 10px;
        }
        .empty-subtext {
            color: #666;
            margin-bottom: 30px;
        }
        .action-buttons {
            display: flex;
            justify-content: center;
            gap: 15px;
            margin-top: 30px;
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
        .btn-primary {
            background: linear-gradient(145deg, #4ecca3, #3db391);
            color: white;
            box-shadow: 0 4px 15px rgba(78, 204, 163, 0.3);
        }
        .btn-secondary {
            background: linear-gradient(145deg, #2d4059, #1f2d3d);
            color: #ccc;
            border: 1px solid #3d5066;
        }
        .btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.4);
            opacity: 0.95;
        }
        .stats-header {
            background: #2d4059;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 30px;
            text-align: center;
        }
        .stats-title {
            color: #4ecca3;
            font-size: 1.5em;
            margin-bottom: 10px;
        }
        .stats-count {
            font-size: 2em;
            color: #e94560;
            font-weight: bold;
        }
    </style>
</head>
<body>
<div class="achievements-container">
    <h1 class="page-title">🏆 Достижения</h1>
    <div class="game-info">Игра: ${game.name}</div>

    <div class="stats-header">
        <div class="stats-title">Всего достижений в игре</div>
        <div class="stats-count">${achievements.size()}</div>
    </div>

    <c:choose>
        <c:when test="${not empty achievements}">
            <div class="achievements-grid">
                <c:forEach var="achievement" items="${achievements}">
                    <div class="achievement-card">
                        <div class="achievement-header">
                            <div class="achievement-icon unlocked">🏆</div>
                            <h3 class="achievement-name">${achievement.name}</h3>
                        </div>
                        <div class="achievement-details">
                            <div class="achievement-exp">
                                🟣 ${achievement.numOfExperience} опыта
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:when>
        <c:otherwise>
            <div class="empty-state">
                <div class="empty-icon">🏆</div>
                <div class="empty-text">В этой игре пока нет достижений</div>
                <div class="empty-subtext">Разработчики могут добавить их в будущем</div>
            </div>
        </c:otherwise>
    </c:choose>

    <div class="action-buttons">
        <a href="/game_page" class="btn btn-primary">🎮 Страница игры</a>
    </div>
</div>
</body>
</html>