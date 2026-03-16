package com.company.gateway.client.jira;

import com.company.gateway.config.JiraProperties;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;

@Component
public class JiraApiClient {
    private final RestTemplate restTemplate;
    private final JiraProperties jiraProperties;

    public JiraApiClient(RestTemplate restTemplate, JiraProperties jiraProperties) {
        this.restTemplate = restTemplate;
        this.jiraProperties = jiraProperties;
    }

    public Map<String, Object> get(String path) {
        ResponseEntity<Map> response = restTemplate.exchange(
                jiraProperties.getBaseUrl() + path,
                HttpMethod.GET,
                new HttpEntity<>(buildHeaders()),
                Map.class);
        return response.getBody();
    }

    public Map<String, Object> getWithQuery(String path, Map<String, String> queryParams) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(jiraProperties.getBaseUrl() + path);
        queryParams.forEach(builder::queryParam);
        ResponseEntity<Map> response = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                new HttpEntity<>(buildHeaders()),
                Map.class);
        return response.getBody();
    }

    public Map<String, Object> post(String path, Object requestBody) {
        ResponseEntity<Map> response = restTemplate.exchange(
                jiraProperties.getBaseUrl() + path,
                HttpMethod.POST,
                new HttpEntity<>(requestBody, buildHeaders()),
                Map.class);
        return response.getBody();
    }

    private HttpHeaders buildHeaders() {
        String auth = jiraProperties.getUsername() + ":" + jiraProperties.getPassword();
        String encoded = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set(HttpHeaders.AUTHORIZATION, "Basic " + encoded);
        return headers;
    }
}
