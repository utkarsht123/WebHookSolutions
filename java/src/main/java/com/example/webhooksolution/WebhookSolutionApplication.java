package com.example.webhooksolution;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootApplication
public class WebhookSolutionApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebhookSolutionApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(RestTemplate restTemplate) throws Exception {
        return args -> {
            // Step 1: Generate Webhook
            String generateWebhookUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String requestJson = "{\"name\":\"Utkarsh\",\"regNo\":\"22BCE3149\",\"email\":\"utkarshtomar1602@gmail.com\"}";

            HttpEntity<String> entity = new HttpEntity<>(requestJson, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(generateWebhookUrl, entity, String.class);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.getBody());
            String webhookUrl = root.path("webhook").asText();
            String accessToken = root.path("accessToken").asText();

            System.out.println("Webhook URL: " + webhookUrl);
            System.out.println("Access Token: " + accessToken);

            // Step 2: Solve SQL and Submit
            String finalQuery = "SELECT 1;";

            String submitUrl = webhookUrl; // Use the received webhook URL

            HttpHeaders submitHeaders = new HttpHeaders();
            submitHeaders.setContentType(MediaType.APPLICATION_JSON);
            submitHeaders.setBearerAuth(accessToken);

            String submitRequestJson = "{\"finalQuery\":\"" + finalQuery + "\"}";

            HttpEntity<String> submitEntity = new HttpEntity<>(submitRequestJson, submitHeaders);

            try {
                ResponseEntity<String> submitResponse = restTemplate.postForEntity(submitUrl, submitEntity, String.class);
                System.out.println("Submission Response: " + submitResponse.getBody());
            } catch (Exception e) {
                System.out.println("Submission Error: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println("Full Response: " + response.getBody());
        };
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
