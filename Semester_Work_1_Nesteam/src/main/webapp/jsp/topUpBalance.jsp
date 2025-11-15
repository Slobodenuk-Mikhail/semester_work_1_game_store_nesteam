<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Пополнение баланса</title>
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
            max-width: 500px;
            width: 100%;
        }
        .header {
            text-align: center;
            margin-bottom: 40px;
        }
        .header h1 {
            color: #e94560;
            font-size: 2.5em;
            margin-bottom: 10px;
        }
        .form-card {
            background: linear-gradient(145deg, #16213e, #0f3460);
            border-radius: 20px;
            padding: 40px;
            border: 1px solid #2d4059;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
        }
        .form-group {
            margin-bottom: 25px;
        }
        label {
            display: block;
            color: #ccc;
            margin-bottom: 8px;
            font-weight: bold;
            font-size: 1.1em;
        }
        input[type="text"], input[type="number"] {
            width: 100%;
            padding: 15px;
            border: 2px solid #2d4059;
            border-radius: 10px;
            background: #0f3460;
            color: #fff;
            font-size: 1.1em;
            transition: all 0.3s ease;
            box-sizing: border-box;
        }
        input[type="text"]:focus, input[type="number"]:focus {
            outline: none;
            border-color: #e94560;
            box-shadow: 0 0 10px rgba(233, 69, 96, 0.3);
        }
        input[type="text"]::placeholder, input[type="number"]::placeholder {
            color: #666;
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
        .back-btn {
            background: linear-gradient(145deg, #2d4059, #1a2a3a);
            display: block;
            text-align: center;
            margin-top: 15px;
        }
        .back-btn:hover {
            background: linear-gradient(145deg, #3d5069, #2a3a4a);
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h1>Пополнение баланса</h1>
    </div>

    <div class="form-card">
        <form action="/top_up_balance" method="post">
            <div class="form-group">
                <label for="amountOfDeposit">Сумма пополнения ($):</label>
                <input type="number" id="amountOfDeposit" name="amountOfDeposit"
                       placeholder="Введите сумму" step="0.01" min="0.01" max="10000" required>
            </div>

            <div class="btn-group">
                <input type="submit" value="Пополнить баланс" class="btn">
            </div>
        </form>

        <a href="/user_menu" class="btn back-btn">← Назад в меню</a>
    </div>
</div>
</body>
</html>