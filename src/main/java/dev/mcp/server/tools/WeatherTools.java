package dev.mcp.server.tools;

import dev.mcp.server.domain.WeatherResponse;
import dev.mcp.server.service.WeatherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class WeatherTools {

    private final WeatherService weatherService;

    @Tool(
            name = "get_weather",
            description = "Get current weather for a given city"
    )
    public WeatherResponse getWeather(
            @ToolParam(description = "City name") String city) {

        log.info("[MCP] get_weather called for city={}", city);

        return weatherService.getWeather(city);
    }
}