package servlets;

// Importación de las librerías necesarias para usar servlets
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

// Anotación que define la URL donde se accede a este servlet
@WebServlet("/FibonacciServlet")
public class FibonacciServlet extends HttpServlet {

    // Método que se ejecuta cuando el formulario envía datos por POST
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Establece el tipo de contenido que se enviará al navegador (HTML)
        resp.setContentType("text/html");

        // Obtenemos el parámetro cantidad enviado desde el formulario y lo convertimos a entero
        int n = Integer.parseInt(req.getParameter("cantidad"));

        // Variables iniciales de la serie de Fibonacci
        int a = 0, b = 1;

        // Crea un objeto para escribir la respuesta HTML
        PrintWriter out = resp.getWriter();

        // Estructura básica de la página HTML de respuesta
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Fibonacci Servlet</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>Serie Fibonacci de " + n + " términos</h2>");
        out.println("<p>");

        // Bucle para calcular y mostrar los n términos de la serie de Fibonacci
        for (int i = 1; i <= n; i++) {
            out.print(a + " ");  // Imprime el número actual
            int siguiente = a + b; // Calcula el siguiente número como la suma de los dos anteriores
            a = b;                 // Mueve el segundo número a la primera posición
            b = siguiente;         // Guarda el nuevo número en la segunda posición
        }

        out.println("</p>");

        // Enlace para volver a la página principal
        out.println("<a href='/repasoprueba/index.html'>Volver</a>");
        out.println("</body>");
        out.println("</html>");
    }
}
