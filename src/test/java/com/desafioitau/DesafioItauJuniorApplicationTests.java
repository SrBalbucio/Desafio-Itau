package com.desafioitau;

import org.json.JSONObject;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class DesafioItauJuniorApplicationTests {

    @Test
    @DisplayName("Adds Transactions")
    @Order(1)
    public void addTransaction() throws IOException {
        Connection connection = Jsoup.connect("http://localhost:8080/transacao")
                .header("User-Agent", "Mozilla/5.0")
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .method(Connection.Method.POST)
                .followRedirects(true)
                .ignoreContentType(true)
                .ignoreHttpErrors(true);

        Connection.Response response = connection.requestBody(new JSONObject().put("dataHora", OffsetDateTime.now()).put("valor", 10.90).toString()).execute();
        assertEquals(200, response.statusCode());
        response = connection.requestBody(new JSONObject().put("dataHora", OffsetDateTime.now()).put("valor", 10).toString()).execute();
        assertEquals(200, response.statusCode());
        response = connection.requestBody(new JSONObject().put("dataHora", OffsetDateTime.now()).put("valor", 100).toString()).execute();
        assertEquals(200, response.statusCode());
        response = connection.requestBody(new JSONObject().put("dataHora", OffsetDateTime.now()).put("valor", 20).toString()).execute();
        assertEquals(200, response.statusCode());
        response = connection.requestBody(new JSONObject().put("dataHora", OffsetDateTime.now()).put("valor", 430).toString()).execute();
        assertEquals(200, response.statusCode());
        response = connection.requestBody(new JSONObject().put("dataHora", OffsetDateTime.now()).put("valor", 10.45).toString()).execute();
        assertEquals(200, response.statusCode());
        response = connection.requestBody(new JSONObject().put("dataHora", OffsetDateTime.now()).put("valor", 4).toString()).execute();
        assertEquals(200, response.statusCode());
    }

    @Test
    @DisplayName("Check Statistics")
    @Order(2)
    public void checkStatistics() throws IOException {
        Connection connection = Jsoup.connect("http://localhost:8080/estatistica")
                .header("User-Agent", "Mozilla/5.0")
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .method(Connection.Method.GET)
                .followRedirects(true)
                .ignoreContentType(true)
                .ignoreHttpErrors(true);

        Connection.Response response = connection.execute();
        JSONObject statatics = new JSONObject(response.body());
        System.out.println(statatics.toString());
        assertEquals(200, response.statusCode());
        assertEquals(7, statatics.getInt("count"));
        assertEquals(585.35, statatics.getDouble("sum"));
    }

    @Test
    @DisplayName("Clear Transactions")
    @Order(3)
    public void clearTransactions() throws IOException {
        Connection connection = Jsoup.connect("http://localhost:8080/transacao")
                .header("User-Agent", "Mozilla/5.0")
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .method(Connection.Method.DELETE)
                .followRedirects(true)
                .ignoreContentType(true)
                .ignoreHttpErrors(true);

        Connection.Response response = connection.execute();
        assertEquals(200, response.statusCode());
    }

    @Test
    @DisplayName("Check If Cleared")
    @Order(4)
    public void checkIfCleared() throws IOException {
        Connection connection = Jsoup.connect("http://localhost:8080/estatistica")
                .header("User-Agent", "Mozilla/5.0")
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .method(Connection.Method.GET)
                .followRedirects(true)
                .ignoreContentType(true)
                .ignoreHttpErrors(true);

        Connection.Response response = connection.execute();
        JSONObject statatics = new JSONObject(response.body());
        System.out.println(statatics);
        assertEquals(200, response.statusCode());
        assertEquals(0, statatics.getInt("count"));
    }
}
