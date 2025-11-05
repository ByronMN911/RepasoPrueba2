package servlets;

// Importamos las clases necesarias para manejar Servlets y solicitudes HTTP
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

// Anotación que indica la ruta (URL) a la que se accede para ejecutar este servlet
@WebServlet("/palindromoServlet")
public class PalindromoServlet extends HttpServlet {

    // Metodo que se ejecuta cuando el formulario envía datos mediante POST
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Definimos que la respuesta que se enviará al navegador será de tipo HTML
        resp.setContentType("text/html");

        /*Capturamos la cadena de texto ingresada por el usuario desde el formulario
         *Convertimos a minúsculas con toLowerCase()
         *Quitamos todos los espacios en blanco con replaceAll("\\s+", ""), no se utiliza
         *el metodo .trim() ya que este solo elimina los espacios en blanco del inicio y el final
         *de una cadena de texto, en cambio "\\s+" es una expresión regular que significa uno o más
         *espacios en blanco los cuales son reemplazados con "", es decir elimina los espacios en blanco.
         */
        String texto = req.getParameter("texto").toLowerCase().replaceAll("\\s+", "");

        // Invertimos la cadena utilizando StringBuilder y su metodo reverse()
        String invertido = new StringBuilder(texto).reverse().toString();

        // Creamos un objeto PrintWriter para poder escribir directamente en la página de respuesta
        PrintWriter out = resp.getWriter();

        // Comenzamos a construir la estructura HTML que mostrará el resultado
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Verificar Palíndromo</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>Resultado de la palabra o frase ingresada</h2>");

        // Comparamos si el texto original (sin espacios ni mayúsculas) es igual al texto invertido
        if (texto.equals(invertido)) {
            // Si son iguales, la cadena es un palíndromo
            out.println("<p>La cadena de texto <strong>" + texto + "</strong> es un palíndromo.</p>");
        } else {
            // Si no son iguales, no es un palíndromo
            out.println("<p>La cadena de texto <strong>" + texto + "</strong> no es un palíndromo.</p>");
        }

        // Agregamos un enlace para volver a la página principal
        out.println("<a href='/repasoprueba/index.html'>Volver</a>");
        out.println("</body>");
        out.println("</html>");
    }
}
