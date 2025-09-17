<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Juego de Ovnis 👾</title>
    <link rel="stylesheet" href="style.css" />
</head>
<body>
    <h2>Bienvenido al juego ${sessionScope.playerName} 🎮</h2>
    <h3>${sessionScope.currentQuestion}</h3>

    <form action="game" method="post">
        <c:forEach var="option" items="${options}">
            <label>
                <input type="radio" name="choice" value="${option}" required /> ${option}
            </label><br/>
        </c:forEach>
        <br/>
        <input type="submit" value="Adivinar 🚀" />
    </form>
</body>
</html>


