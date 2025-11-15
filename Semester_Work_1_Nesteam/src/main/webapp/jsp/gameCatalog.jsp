<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Каталог игр</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #1a1a2e;
            color: #fff;
            margin: 0;
            padding: 20px;
        }

        .catalog-header {
            text-align: center;
            margin-bottom: 30px;
        }

        .catalog-container {
            display: flex;
            gap: 30px;
            max-width: 1400px;
            margin: 0 auto;
        }

        .filter-panel {
            width: 280px;
            background: linear-gradient(145deg, #16213e, #0f3460);
            border-radius: 15px;
            padding: 20px;
            border: 1px solid #2d4059;
            height: fit-content;
        }

        .filter-section {
            margin-bottom: 25px;
        }

        .filter-title {
            font-size: 1.2em;
            font-weight: bold;
            color: #e94560;
            margin-bottom: 15px;
            border-bottom: 2px solid #2d4059;
            padding-bottom: 8px;
        }

        .genre-list {
            display: flex;
            flex-direction: column;
            gap: 10px;
        }

        .genre-checkbox {
            display: flex;
            align-items: center;
            gap: 10px;
            cursor: pointer;
        }

        .genre-checkbox input[type="checkbox"] {
            width: 18px;
            height: 18px;
            cursor: pointer;
        }

        .price-filter {
            display: flex;
            flex-direction: column;
            gap: 15px;
        }

        .price-range {
            width: 100%;
            height: 6px;
            background: #2d4059;
            border-radius: 3px;
            outline: none;
            -webkit-appearance: none;
        }

        .price-range::-webkit-slider-thumb {
            -webkit-appearance: none;
            width: 20px;
            height: 20px;
            background: #e94560;
            border-radius: 50%;
            cursor: pointer;
        }

        .rating-filter {
            display: flex;
            flex-direction: column;
            gap: 15px;
        }

        .rating-range {
            width: 100%;
            height: 6px;
            background: #2d4059;
            border-radius: 3px;
            outline: none;
            -webkit-appearance: none;
        }

        .rating-range::-webkit-slider-thumb {
            -webkit-appearance: none;
            width: 20px;
            height: 20px;
            background: #4ecca3;
            border-radius: 50%;
            cursor: pointer;
        }

        .price-values, .rating-values {
            display: flex;
            justify-content: space-between;
            font-size: 0.9em;
            color: #ccc;
        }

        .filter-buttons {
            display: flex;
            gap: 10px;
            margin-top: 20px;
        }

        .filter-btn {
            flex: 1;
            padding: 10px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-weight: bold;
            transition: all 0.3s ease;
        }

        .apply-filter {
            background: linear-gradient(145deg, #4ecca3, #3db391);
            color: white;
        }

        .reset-filter {
            background: linear-gradient(145deg, #e94560, #c73550);
            color: white;
        }

        .filter-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 15px rgba(0,0,0,0.3);
        }

        .games-grid {
            flex: 1;
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
            gap: 20px;
        }

        .user-menu-btn {
            background: linear-gradient(145deg, #e94560, #c73550);
            color: white;
            border: none;
            padding: 12px 24px;
            border-radius: 25px;
            cursor: pointer;
            font-size: 1em;
            font-weight: bold;
            transition: all 0.3s ease;
            text-decoration: none;
            display: inline-block;
            box-shadow: 0 4px 15px rgba(233, 69, 96, 0.3);
        }
        .user-menu-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 20px rgba(233, 69, 96, 0.4);
            background: linear-gradient(145deg, #ff5570, #e94560);
            text-decoration: none;
            color: white;
        }

        .game-card {
            background: linear-gradient(145deg, #16213e, #0f3460);
            border-radius: 15px;
            padding: 20px;
            text-decoration: none;
            color: inherit;
            transition: transform 0.3s, box-shadow 0.3s;
            border: 1px solid #2d4059;
            /* Фиксированная высота и запрет растягивания */
            height: 120px;
            min-height: 120px;
            max-height: 120px;
            display: flex;
            flex-direction: column;
            justify-content: space-between;
            box-sizing: border-box;
            /* Запрет выделения текста */
            user-select: none;
            -webkit-user-select: none;
            -moz-user-select: none;
            -ms-user-select: none;
        }

        .game-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.3);
            text-decoration: none;
            color: inherit;
        }

        .game-title {
            font-size: 1.4em;
            font-weight: bold;
            margin-bottom: 10px;
            color: #e94560;
            /* Ограничение текста и многоточие */
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
            line-height: 1.2;
        }

        .game-info {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-top: auto;
            /* Фиксированная высота для нижней части */
            min-height: 30px;
        }

        .game-price {
            font-size: 1.2em;
            font-weight: bold;
            color: #4ecca3;
            white-space: nowrap;
        }

        .game-rating {
            background: #e94560;
            color: white;
            padding: 5px 10px;
            border-radius: 20px;
            font-size: 0.9em;
            white-space: nowrap;
        }

        .no-games {
            text-align: center;
            grid-column: 1 / -1;
            padding: 40px;
            color: #ccc;
        }

        /* Стили для формы и кнопки внутри карточки */
        .game-card form {
            all: unset;
            display: flex;
            flex-direction: column;
            height: 100%;
            width: 100%;
        }

        .game-card button {
            all: unset;
            cursor: pointer;
            display: flex;
            flex-direction: column;
            height: 100%;
            width: 100%;
            text-align: left;
        }

        .game-card button:focus {
            outline: none;
        }

    </style>
</head>
<body>

<div class="catalog-header">
    <h1>🎮 Каталог игр</h1>
    <p>Выберите игру для просмотра подробностей</p>
    <a href="/user_menu" class="user-menu-btn">👤 В меню</a>
</div>

<div class="catalog-container">
    <!-- Панель фильтров -->
    <div class="filter-panel">
        <form id="filterForm" action="/game_catalog" method="get">
            <input type="hidden" name="isFiltered" value="true">

            <!-- Фильтр по жанрам -->
            <div class="filter-section">
                <div class="filter-title">🎭 Жанры</div>
                <div class="genre-list">
                    <c:forEach var="genre" items="${allGenres}">
                        <label class="genre-checkbox">
                            <input type="checkbox" name="genreList" value="${genre}"
                                ${not empty selectedGenres and selectedGenres.contains(genre) ? 'checked' : ''}>
                                ${genre}
                        </label>
                    </c:forEach>
                </div>
            </div>

            <!-- Фильтр по цене -->
            <div class="filter-section">
                <div class="filter-title">💰 Цена</div>
                <div class="price-filter">
                    <input type="range" id="priceRange" name="maxPrice" class="price-range"
                           min="0" max="100" step="0.1"
                           value="${not empty maxPrice ? maxPrice : 100}"
                           onchange="document.getElementById('currentPrice').textContent = this.value + ' $'">
                    <div class="price-values">
                        <span>0 $</span>
                        <span id="currentPrice">${not empty maxPrice ? maxPrice : 100} $</span>
                    </div>
                </div>
            </div>

            <!-- Фильтр по рейтингу -->
            <div class="filter-section">
                <div class="filter-title">⭐ Рейтинг</div>
                <div class="rating-filter">
                    <input type="range" id="ratingRange" name="minRating" class="rating-range"
                           min="0" max="5" step="0.1"
                           value="${not empty minRating ? minRating : 0}"
                           onchange="document.getElementById('currentRating').textContent = this.value + ' ⭐'">
                    <div class="rating-values">
                        <span>0 ⭐</span>
                        <span id="currentRating">${not empty minRating ? minRating : 0} ⭐</span>
                    </div>
                </div>
            </div>

            <!-- Кнопки фильтрации -->
            <div class="filter-buttons">
                <button type="submit" class="filter-btn apply-filter">Применить</button>
                <a href="/game_catalog?isFiltered=false" class="filter-btn reset-filter" style="text-decoration: none; text-align: center;">Сбросить</a>
            </div>
        </form>
    </div>

    <!-- Сетка игр -->
    <div class="games-grid">
        <c:choose>
            <c:when test="${not empty gameCatalog}">
                <c:forEach var="game" items="${gameCatalog}">
                    <div class="game-card">
                        <form action="/game_catalog" method="post">
                            <input type="hidden" name="gameId" value="${game.id}">
                            <button type="submit">
                                <div class="game-title">${game.name}</div>
                                <div class="game-info">
                                    <div class="game-price">
                                        <c:choose>
                                            <c:when test="${game.price eq 0 or game.price eq 0.00}">Бесплатно</c:when>
                                            <c:otherwise>${game.price} $</c:otherwise>
                                        </c:choose>
                                    </div>
                                    <div class="game-rating">⭐ ${game.rating}</div>
                                </div>
                            </button>
                        </form>
                    </div>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <div class="no-games">
                    <h2>😔 Игры не найдены</h2>
                    <p>В каталоге пока нет доступных игр</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</div>

</body>
</html>