package ca.hccis.squash.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import ca.hccis.squash.models.api.TennisApiResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class TennisApiService {

    private final ObjectMapper objectMapper;

    public TennisApiService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Value("${livetennis.api.base-url}")
    private String baseUrl;

    @Value("${livetennis.api.key}")
    private String apiKey;

    private final HttpClient httpClient =
            HttpClient.newHttpClient();

    public TennisApiResponse searchPlayers(String searchTerm)
            throws Exception {

        // Encode the search term for use in a URL.
        String encodedSearch = URLEncoder.encode(
                searchTerm,
                StandardCharsets.UTF_8
        );

        // Build the API request URL.
        String url = baseUrl + "/players?search=" + encodedSearch;

        // Create the HTTP request.
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("X-API-Key", apiKey)
                .header("Accept", "application/json")
                .GET()
                .build();

        // Send the request and receive the response.
        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        // Check whether the request was successful.
        if (response.statusCode() != 200) {
            throw new RuntimeException(
                    "API request failed: " + response.statusCode()
            );
        }

        return objectMapper.readValue(
                response.body(),
                TennisApiResponse.class
        );
    }
}
