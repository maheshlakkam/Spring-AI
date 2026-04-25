package com.example.mcp.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

/**
 * The {@code WeatherService} class provides functionality to retrieve weather
 * details for a given location.
 * 
 * This service is integrated with the Model Context Protocol (MCP) framework,
 * allowing external tools to query weather information by location name.
 * 
 * Note:In a real-world scenario, this method would call a weather REST API to
 * fetch live weather data. Currently, it returns a static response for
 * demonstration purposes.
 * </p>
 *
 * @author
 * @version 1.0
 */
@Service
public class WeatherService {
	private static final Logger logger = LoggerFactory.getLogger(WeatherService.class);

	/**
	 * Retrieves weather details for the specified location.
	 * 
	 * This method is exposed as an MCP tool, enabling external systems to call it
	 * directly. It logs the incoming request and returns weather information.
	 * Currently, the response is hardcoded as "Sunny and light winds" for
	 * demonstration purposes.
	 * </p>
	 *
	 * @param location the name of the location.
	 * @return a {@code String} containing weather information.
	 */
	@McpTool(description = "Get weather details by location")
	public String getWeatherDetails(@McpToolParam(description = "Location name") String location) {
		logger.info("MCP Server Weather Tool is called with {}", location);
		// In a real implementation, call a Weather REST API and return live weather
		// information.
		return "Sunny and light winds";
	}
}
