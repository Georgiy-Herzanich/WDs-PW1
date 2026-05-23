<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Головна сторінка - PW1</title>
    <style>
        body { font-family: sans-serif; padding: 2rem; line-height: 1.6; }
        .nav-link { display: inline-block; margin: 0.5rem 0; padding: 0.5rem 1rem; background: #eee; text-decoration: none; border-radius: 4px; color: #333; }
        .nav-link:hover { background: #ddd; }
    </style>
</head>
<body>
    <h1>Ласкаво просимо!</h1>
    <nav aria-label="Головна навігація">
        <a href="hello-servlet" class="nav-link" aria-label="Перейти до Hello Servlet">Hello Servlet</a> <br/>
        <a href="list-Servlet" class="nav-link" aria-label="Перейти до списку продуктів (Перше завдання)">Перше завдання (Список продуктів)</a> <br/>
        <a href="simple-Http-Servlet" class="nav-link" aria-label="Перейти до Simple HTTP Servlet (Третє завдання)">Третє завдання (HTTP Info)</a>
    </nav>
</body>
</html>
