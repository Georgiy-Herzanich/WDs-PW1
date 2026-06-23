<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Головна - Привітання</title>
    <style>
        nav ul { list-style: none; padding: 0; }
        nav li { margin-bottom: 0.5rem; }
        h1 { color: #333; }
    </style>
</head>
<body>
<h1><%= "Вітаємо у нашому сервісі!" %></h1>
<nav aria-label="Головне меню">
    <ul>
        <li><a href="hello-servlet">Привітання</a></li>
        <li><a href="list-Servlet">Список товарів (Перше завдання)</a></li>
        <li><a href="simple-Http-Servlet">Інформація про запит (Третє завдання)</a></li>
    </ul>
</nav>
</body>
</html>
