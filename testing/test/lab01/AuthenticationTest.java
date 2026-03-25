package lab01;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.Test;

public class AuthenticationTest {
    @Test
    public void testLogin() throws IOException, InterruptedException{
        String url = "http://localhost:3050/auth/login";
        String email = "john@mail.com";
        String pwd= "changeme";
        HttpClient http = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(url)).POST(
            HttpRequest.BodyPublishers.ofString("{\"email\":\""+email+"\",\"password\":\""+pwd+"\"}")
        )
        .header("Content-Type", "application/json")
        .build();
        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(200, response.statusCode());
    }

    @Test
        public void testLoginWrongPassword() throws IOException, InterruptedException {
        String url = "http://localhost:3050/auth/login";
        String email = "john@mail.com";
        String pwd = "wrongpassword";
        
        HttpClient http = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString("{\"email\":\""+email+"\",\"password\":\""+pwd+"\"}"))
            .build();

        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        
        assertEquals(401, response.statusCode());
    }

    @Test
        public void testLoginUserNotFound() throws IOException, InterruptedException {
        String url = "http://localhost:3050/auth/login";
        String email = "nobody@exists.com";
        String pwd = "anypassword";

        HttpClient http = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString("{\"email\":\""+email+"\",\"password\":\""+pwd+"\"}"))
            .build();

        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        assertTrue(response.statusCode() == 401 || response.statusCode() == 404);
    }
}

