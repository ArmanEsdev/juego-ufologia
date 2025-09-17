<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Resultado 🚀</title>
    <link rel="stylesheet" href="style.css" />
</head>
<body>
    <h2>Resultado de tu intento</h2>

    <p><strong>Jugador:</strong> ${playerName}</p>
    <p><strong>Pregunta #:</strong> ${questionCount}</p>

    <c:set var="totalQuestions" value="3" />
    <c:set var="progressPercent" value="${(questionCount * 100) / totalQuestions}" />

    <div class="progress-bar">
        <div class="progress-fill" style="width: ${progressPercent}%"></div>
    </div>
    <p>Progreso: ${questionCount} de ${totalQuestions} preguntas</p>

    <p>
        Elegiste: <strong>${guess}</strong><br/>
        Respuesta real: <strong>${actual}</strong><br/>
        <c:choose>
            <c:when test="${correct}">
                <span style="color:green;">✔️ ¡Correcto!</span>
            </c:when>
            <c:otherwise>
                <span style="color:red;">❌ Incorrecto</span>
            </c:otherwise>
        </c:choose>
    </p>

    <h3>📜 Historial de intentos:</h3>
    <ul style="list-style: none; padding: 0;">
        <c:forEach var="item" items="${sessionScope.history}">
            <li>${item}</li>
        </c:forEach>
    </ul>

    <c:choose>
        <c:when test="${sessionScope.gameOver}">
            <h2>
                <c:if test="${sessionScope.gameWon}">
                    🎉 ¡Juego ganado, felicitaciones ${playerName}!
                </c:if>
                <c:if test="${!sessionScope.gameWon}">
                    😢 Juego perdido. ¡Sigue intentando!
                </c:if>
            </h2>
            <form action="resetSession.jsp" method="get">
                <input type="submit" value="🔁 Volver a jugar" />
            </form>
        </c:when>
        <c:otherwise>
            <form action="game" method="get">
                <input type="submit" value="➡️ Siguiente pregunta" />
            </form>
        </c:otherwise>
    </c:choose>
</body>
</html>

