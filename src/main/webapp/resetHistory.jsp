<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    session.removeAttribute("history");
    session.removeAttribute("attemptNumber");
    session.removeAttribute("currentQuestion");
    response.sendRedirect("game");
%>
