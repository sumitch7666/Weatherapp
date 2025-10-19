package com.example.weather.service;

import com.example.weather.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class WeatherService {

  private final WebClient webClient;

  @Value("${weather.api.key}")
  private String apiKey;



    public WeatherService(WebClient webClient) {
        this.webClient = webClient;
    }

    public WeatherResponse getWeather(String city){
        WeatherResponse  response  = webClient.get()
                .uri(uriBuilder -> uriBuilder.queryParam("q",city)
                        .queryParam("appid",apiKey)
                        .build())
                .retrieve()
                .bodyToMono(WeatherResponse.class)
                .block();
        return response;

    }
}
