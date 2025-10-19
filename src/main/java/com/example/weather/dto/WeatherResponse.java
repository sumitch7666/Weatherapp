package com.example.weather.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonPropertyOrder({ "cityName", "weather", "main", "wind" ,"coord"})
public class WeatherResponse {
    @JsonProperty("name")
    private String cityName;
    private Coord coord;
    private List<Weather> weather;
    private Main main;
    private Wind wind;


}
