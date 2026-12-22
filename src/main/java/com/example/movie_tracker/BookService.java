
package com.example.movie_tracker;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.core.ParameterizedTypeReference;
import java.util.List;
import java.util.Map;

@Service
public class BookService {

    private final RestClient restClient = RestClient.create();

    public List<Map<String, Object>> getBooks() {
        String url = System.getenv("PARTNER_API_URL");

        return restClient.get()
                .uri(url)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {});
    }
}
