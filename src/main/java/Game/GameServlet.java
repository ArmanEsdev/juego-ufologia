package Game;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class GameServlet extends HttpServlet {

    // Preguntas disponibles para el juego
    private static final String[] QUESTIONS = {
            "¿Cuántos ovnis crees que hay en el Área 51?",
            "¿Cuántas naves recuperó el gobierno entre los años 50 y 70 en Estados Unidos?",
            "¿Cuántos expedientes sin resolver dejó el Proyecto Blue Book?"
    };

    // Maneja la carga inicial del juego y cada nueva pregunta
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // Validar que el jugador tenga nombre
        String playerName = (String) session.getAttribute("playerName");
        if (playerName == null || playerName.isEmpty()) {
            response.sendRedirect("index.jsp");
            return;
        }

        // Generar nueva pregunta aleatoria
        String currentQuestion = QUESTIONS[new Random().nextInt(QUESTIONS.length)];
        session.setAttribute("currentQuestion", currentQuestion);

        // Generar respuesta real
        int actual = GameLogic.getOvniCount();
        session.setAttribute("actual", actual);

        // Generar opciones falsas
        int fake1, fake2;
        Random rand = new Random();
        do { fake1 = rand.nextInt(10) + 1; } while (fake1 == actual);
        do { fake2 = rand.nextInt(10) + 1; } while (fake2 == actual || fake2 == fake1);

        List<Integer> options = new ArrayList<>(Arrays.asList(actual, fake1, fake2));
        Collections.shuffle(options);

        // Enviar opciones a la vista
        request.setAttribute("options", options);
        RequestDispatcher dispatcher = request.getRequestDispatcher("game.jsp");
        dispatcher.forward(request, response);
    }

    // Procesa la respuesta del jugador
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(true);

        // Si el jugador acaba de ingresar su nombre desde index.jsp
        String playerName = request.getParameter("playerName");
        if (playerName != null && !playerName.isEmpty()) {
            session.setAttribute("playerName", playerName);
            session.setAttribute("correctCount", 0);
            session.setAttribute("questionCount", 0);
            session.setAttribute("history", new ArrayList<String>());
            response.sendRedirect("game");
            return;
        }

        // Validar que haya nombre en sesión
        playerName = (String) session.getAttribute("playerName");
        if (playerName == null || playerName.isEmpty()) {
            response.sendRedirect("index.jsp");
            return;
        }

        // Obtener historial
        List<String> history = (List<String>) session.getAttribute("history");
        if (history == null) history = new ArrayList<>();

        // Contador de preguntas
        Integer questionCount = (Integer) session.getAttribute("questionCount");
        if (questionCount == null) questionCount = 0;
        questionCount++;
        session.setAttribute("questionCount", questionCount);

        // Contador de respuestas correctas
        Integer correctCount = (Integer) session.getAttribute("correctCount");
        if (correctCount == null) correctCount = 0;

        // Obtener respuesta real
        Integer actual = (Integer) session.getAttribute("actual");

        // Obtener elección del jugador
        String choiceParam = request.getParameter("choice");
        int choice = -1;
        try {
            choice = Integer.parseInt(choiceParam);
        } catch (NumberFormatException ignored) {}

        boolean correct = (choice == actual);
        if (correct) correctCount++;
        session.setAttribute("correctCount", correctCount);

        // Registrar intento
        String attempt = "Pregunta " + questionCount + ": " + choice +
                " ⇒ Real " + actual + " " + (correct ? "✅ Correcto" : "❌ Incorrecto");
        history.add(attempt);
        session.setAttribute("history", history);

        // Evaluar si el juego terminó
        boolean gameOver = questionCount >= 3;
        boolean gameWon = (gameOver && correctCount == 3);
        session.setAttribute("gameOver", gameOver);
        session.setAttribute("gameWon", gameWon);

        // Pasar datos a result.jsp
        request.setAttribute("playerName", playerName);
        request.setAttribute("questionCount", questionCount);
        request.setAttribute("guess", choice);
        request.setAttribute("actual", actual);
        request.setAttribute("correct", correct);

        RequestDispatcher dispatcher = request.getRequestDispatcher("result.jsp");
        dispatcher.forward(request, response);
    }
}




