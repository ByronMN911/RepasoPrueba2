package servlets;

// Importamos las librerías necesarias para trabajar con Servlets
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

// Anotación que define la URL para acceder a este servlet
@WebServlet("/paresImpares")
public class paresImparesServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // Indicamos que la respuesta será de tipo HTML y usará codificación UTF-8 (para acentos, eñes, etc.)
        response.setContentType("text/html;charset=UTF-8");

        /* Capturamos el valor del parámetro numeros enviado desde el formulario
         *(por ejemplo: "1,2,3,4,5") y lo dividimos en partes usando la coma como separador
         */
        String[] numerosStr = request.getParameter("numeros").split(",");

        // Inicializamos contadores para los números pares e impares
        int pares = 0, impares = 0;

        // Recorremos el arreglo de cadenas (cada número ingresado)
        for (String n : numerosStr) {
            /*Convertimos cada elemento de texto a número entero
             *trim() elimina espacios antes o después del número, esto es
             * necesario ya que estamos parseando String a int.
             */
            int num = Integer.parseInt(n.trim());

            /* Verificamos si el número es par o impar y aumentamos el contador correspondiente
             *Un número es par cuando se puede dividir entre 2 exactamente, es decir, su residuo al dividirlo entre 2 es,
             * por ello utilizamos el operador %
             */
            if (num % 2 == 0) pares++;
            else impares++;
        }

        // Creamos un objeto PrintWriter para enviar la respuesta HTML al navegador
        PrintWriter out = response.getWriter();

        // Construimos la estructura HTML que mostrará los resultados al usuario
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Servlet Pares e Impares</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>Resultado Pares e Impares</h2>");
        out.println("<p>Total de números: " + numerosStr.length + "</p>");
        out.println("<p>Pares: " + pares + "</p>");
        out.println("<p>Impares: " + impares + "</p>");
        out.println("</body>");
        out.println("</html>");
    }
}
