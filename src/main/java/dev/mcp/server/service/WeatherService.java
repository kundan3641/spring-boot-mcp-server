package dev.mcp.server.service;

import dev.mcp.server.domain.WeatherResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class WeatherService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${spring.openweather.api.key}")
    private String apiKey;

    public WeatherResponse getWeather(String city) {
        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + apiKey + "&units=metric";

        try {
            Map response = restTemplate.getForObject(url, Map.class);

            if (response == null || !response.containsKey("main")) {
                throw new RuntimeException("Invalid API response");
            }

            Map main = (Map) response.get("main");
            List weatherList = (List) response.get("weather");
            Map weather = (Map) weatherList.get(0);

            return new WeatherResponse(
                    city,
                    Double.parseDouble(main.get("temp").toString()),
                    weather.get("description").toString()
            );

        } catch (Exception e) {
            log.error("Weather API failed for city={}", city, e);
            throw new RuntimeException("Failed to fetch weather data");
        }
    }
}
