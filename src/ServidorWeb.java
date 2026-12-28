package src;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Servidor Web nativo en Java puro (sin librerias externas).
 * Permite realizar pruebas funcionales con Playwright (Estudiante 7)
 * y pruebas de carga con Apache JMeter (Estudiante 8) sin programar web.
 */
public class ServidorWeb {
    private static GestorCurso gestor = new GestorCurso("Programacion Orientada a Objetos - UCE");

    public static void main(String[] args) throws IOException {
        int puerto = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(puerto), 0);

        server.createContext("/", new InicioHandler());
        server.createContext("/agregar", new AgregarHandler());

        server.setExecutor(null);
        System.out.println("====================================================");
        System.out.println("Servidor Java POO iniciado en: http://localhost:" + puerto);
        System.out.println("Listo para pruebas con Playwright y Apache JMeter.");
        System.out.println("Presiona Ctrl + C para detener.");
        System.out.println("====================================================");
        server.start();
    }

    static class InicioHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            StringBuilder filas = new StringBuilder();
            for (Estudiante est : gestor.obtenerTodos()) {
                String estado = est.getNotaFinal() >= 14.0 ? "APROBADO" : "REPROBADO";
                filas.append("<tr>")
                     .append("<td>").append(est.getCedula()).append("</td>")
                     .append("<td>").append(est.getNombre()).append("</td>")
                     .append("<td>").append(est.getNotaFinal()).append("</td>")
                     .append("<td>").append(estado).append("</td>")
                     .append("</tr>");
            }

            String html = "<!DOCTYPE html><html lang='es'><head><meta charset='UTF-8'>"
                    + "<title>Sistema Academico POO - UCE</title>"
                    + "<style>body{font-family:Arial,sans-serif;max-width:750px;margin:30px auto;padding:20px;}"
                    + "table{width:100%;border-collapse:collapse;margin-top:20px;}"
                    + "th,td{border:1px solid #ccc;padding:8px;text-align:left;}"
                    + "th{background:#003366;color:white;}"
                    + "input{padding:6px;margin:4px;}button{padding:8px 14px;background:#003366;color:white;border:none;cursor:pointer;}</style>"
                    + "</head><body>"
                    + "<h2>Registro de Estudiantes - Java POO (UCE)</h2>"
                    + "<form action='/agregar' method='POST'>"
                    + "<input type='text' name='cedula' placeholder='Cedula' required>"
                    + "<input type='text' name='nombre' placeholder='Nombre completo' required>"
                    + "<input type='number' step='0.1' min='0' max='20' name='nota' placeholder='Nota (0-20)' required>"
                    + "<button type='submit'>Registrar Estudiante</button>"
                    + "</form>"
                    + "<table><thead><tr><th>Cedula</th><th>Nombre</th><th>Nota Final</th><th>Estado</th></tr></thead>"
                    + "<tbody>" + filas + "</tbody></table>"
                    + "</body></html>";

            byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }
    }

    static class AgregarHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                Map<String, String> params = parsearFormulario(body);
                String cedula = params.getOrDefault("cedula", "0000000000");
                String nombre = params.getOrDefault("nombre", "Estudiante");
                double nota = 0.0;
                try {
                    nota = Double.parseDouble(params.getOrDefault("nota", "0"));
                } catch (NumberFormatException ignored) {}

                gestor.agregarEstudiante(new Estudiante(cedula, nombre, nota));
            }
            exchange.getResponseHeaders().set("Location", "/");
            exchange.sendResponseHeaders(302, -1);
        }

        private Map<String, String> parsearFormulario(String body) {
            Map<String, String> map = new HashMap<>();
            for (String par : body.split("&")) {
                String[] kv = par.split("=");
                if (kv.length == 2) {
                    map.put(URLDecoder.decode(kv[0], StandardCharsets.UTF_8),
                            URLDecoder.decode(kv[1], StandardCharsets.UTF_8));
                }
            }
            return map;
        }
    }
}
