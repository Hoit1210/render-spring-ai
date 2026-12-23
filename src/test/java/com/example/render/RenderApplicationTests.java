package com.example.render;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class RenderApplicationTests {

    @LocalServerPort
    int port;

    @Test
    void homeRendersThymeleafPage() throws Exception {
        var request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/")).build();

        try (var client = HttpClient.newHttpClient()) {
            var response = client.send(request, HttpResponse.BodyHandlers.ofString());

            assertThat(response.statusCode()).isEqualTo(200);
            assertThat(response.body()).contains("<h1>Hello Render!</h1>");
            assertThat(response.body()).doesNotContain("th:text");
        }
    }
}
