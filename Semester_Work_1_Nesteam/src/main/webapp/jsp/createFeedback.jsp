<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Написать отзыв</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #1a1a2e;
            color: #fff;
            margin: 0;
            padding: 20px;
        }
        .feedback-container {
            max-width: 600px;
            margin: 0 auto;
            background: linear-gradient(145deg, #16213e, #0f3460);
            border-radius: 15px;
            padding: 30px;
            border: 1px solid #2d4059;
        }
        .feedback-title {
            font-size: 2em;
            color: #e94560;
            margin-bottom: 25px;
            text-align: center;
        }
        .form-group {
            margin-bottom: 20px;
        }
        .form-label {
            display: block;
            margin-bottom: 8px;
            color: #ccc;
            font-weight: 600;
        }
        .form-textarea {
            width: 100%;
            min-height: 150px;
            padding: 12px;
            background: #2d4059;
            border: 1px solid #3d5066;
            border-radius: 8px;
            color: #fff;
            font-size: 1em;
            resize: vertical;
            box-sizing: border-box;
        }
        .form-textarea:focus {
            outline: none;
            border-color: #4ecca3;
            box-shadow: 0 0 0 2px rgba(78, 204, 163, 0.2);
        }
        .rating-container {
            display: flex;
            align-items: center;
            gap: 15px;
            margin-bottom: 20px;
        }
        .rating-label {
            color: #ccc;
            font-weight: 600;
        }
        .rating-select {
            padding: 8px 12px;
            background: #2d4059;
            border: 1px solid #3d5066;
            border-radius: 8px;
            color: #fff;
            font-size: 1em;
        }
        .rating-select:focus {
            outline: none;
            border-color: #4ecca3;
        }
        .action-buttons {
            display: flex;
            gap: 15px;
            justify-content: center;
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
            min-width: 120px;
        }
        .btn-submit {
            background: linear-gradient(145deg, #4ecca3, #3db391);
            color: white;
            box-shadow: 0 4px 15px rgba(78, 204, 163, 0.3);
        }
        .btn-cancel {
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
        .game-info {
            background: #2d4059;
            padding: 15px;
            border-radius: 10px;
            margin-bottom: 25px;
            border-left: 4px solid #e94560;
        }
        .game-name {
            font-size: 1.2em;
            color: #4ecca3;
            margin: 0;
        }
        .error-message {
            background: linear-gradient(145deg, #e94560, #c73550);
            color: white;
            padding: 10px 15px;
            border-radius: 8px;
            margin-bottom: 20px;
            text-align: center;
        }
    </style>
</head>
<body>
<div class="feedback-container">
    <h1 class="feedback-title">Написать отзыв</h1>

    <div class="game-info">
        <h3 class="game-name">Игра: ${game.name}</h3>
    </div>

    <c:if test="${param.error != null}">
        <div class="error-message">
            ❌ Произошла ошибка при сохранении отзыва. Попробуйте снова.
        </div>
    </c:if>

    <form action="/create_feedback" method="post">
        <div class="form-group">
            <label class="form-label" for="feedbackText">Текст отзыва:</label>
            <textarea
                    id="feedbackText"
                    name="feedbackText"
                    class="form-textarea"
                    placeholder="Напишите ваш отзыв о игре..."
                    ></textarea>
        </div>

        <div class="rating-container">
            <label class="rating-label" for="mark">Оценка:</label>
            <select id="mark" name="mark" class="rating-select" required>
                <option value="">Выберите оценку</option>
                <option value="1" ${param.mark == '1' ? 'selected' : ''}>1</option>
                <option value="2" ${param.mark == '2' ? 'selected' : ''}>2</option>
                <option value="3" ${param.mark == '3' ? 'selected' : ''}>3</option>
                <option value="4" ${param.mark == '4' ? 'selected' : ''}>4</option>
                <option value="5" ${param.mark == '5' ? 'selected' : ''}>5</option>
            </select>
        </div>

        <div class="action-buttons">
            <button type="submit" class="btn btn-submit">📝 Отправить отзыв</button>
            <a href="/game_page" class="btn btn-cancel">❌ Отмена</a>
        </div>
    </form>
</div>
</body>
</html>