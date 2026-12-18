package edu.ec.monster.MONGODB_JAVA_GR03;

import java.net.CookieManager;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.*;

@EnabledIfEnvironmentVariable(named = "SIGH_INTEGRATION", matches = "true")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class MongodbJavaGr03IntegrationTests {

    @LocalServerPort
    int port;

    HttpClient client;
    final String usuarioPrueba = System.getenv().getOrDefault("SIGH_TEST_USER", "demo.sigh");
    final String clavePrueba = System.getenv().getOrDefault("SIGH_TEST_CLAVE", "Sigh2026");

    @BeforeEach
    void nuevoCliente() {
        client = HttpClient.newBuilder()
                .cookieHandler(new CookieManager())
                .followRedirects(HttpClient.Redirect.NEVER)
                .build();
    }

    HttpResponse<String> call(String method, String path, String body) throws Exception {
        var builder = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + "/api/" + path));
        builder.header("Content-Type", "application/json");
        return client.send(
                builder.method(method, body == null
                        ? HttpRequest.BodyPublishers.noBody()
                        : HttpRequest.BodyPublishers.ofString(body)).build(),
                HttpResponse.BodyHandlers.ofString());
    }

    HttpResponse<String> login(String usuario, String clave) throws Exception {
        String form = "usuario=" + URLEncoder.encode(usuario, StandardCharsets.UTF_8)
                + "&clave=" + URLEncoder.encode(clave, StandardCharsets.UTF_8);
        var request = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + "/login"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(form))
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    @Test
    void loginProtegeLaApiYControlaPerfiles() throws Exception {
        assertEquals(401, call("GET", "usuarios", null).statusCode());
        var fallido = login(usuarioPrueba, "clave-incorrecta");
        assertEquals(200, fallido.statusCode());
        assertTrue(fallido.body().contains("incorrectos"));

        var loginEnf = login("luis.mora", clavePrueba);
        assertEquals(302, loginEnf.statusCode());
        assertEquals(403, call("GET", "departamentos", null).statusCode());

        nuevoCliente();
        var correcto = login(usuarioPrueba, clavePrueba);
        assertEquals(302, correcto.statusCode());
        assertTrue(correcto.headers().firstValue("Location").orElse("").contains("/inicio"));
        assertEquals(200, call("GET", "usuarios", null).statusCode());
        assertEquals(200, call("GET", "departamentos", null).statusCode());
    }

    @Test
    void vistasLoginEInicioRespondenCorrectamente() throws Exception {
        var loginPage = client.send(
                HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + "/login")).GET().build(),
                HttpResponse.BodyHandlers.ofString());
        assertEquals(200, loginPage.statusCode());
        assertTrue(loginPage.body().contains("Iniciar sesión"));

        assertEquals(302, login(usuarioPrueba, clavePrueba).statusCode());
        var inicio = client.send(
                HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + "/inicio")).GET().build(),
                HttpResponse.BodyHandlers.ofString());
        assertEquals(200, inicio.statusCode());
        assertTrue(inicio.body().contains("Panel principal"));
        assertTrue(inicio.body().contains("Colección PEDEP_DEPART"));
    }
}