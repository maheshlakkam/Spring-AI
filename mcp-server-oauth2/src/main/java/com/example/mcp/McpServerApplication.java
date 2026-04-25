package com.example.mcp;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.mcp.tools.CourseService;
import com.example.mcp.tools.WeatherService;

@SpringBootApplication
public class McpServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpServerApplication.class, args);
	}

	/**
	 * Registers MCP tool callbacks for {@link WeatherService} and
	 * {@link CourseService}.
	 * <p>
	 * This method uses {@link MethodToolCallbackProvider} to automatically expose
	 * annotated methods from the provided service objects as MCP tools. These tools
	 * can then be invoked externally through the MCP framework.
	 * </p>
	 *
	 * @param weatherService the {@link WeatherService} instance providing
	 *                       weather-related tools.
	 * @param courseService  the {@link CourseService} instance providing
	 *                       course-related tools.
	 * @return a {@link ToolCallbackProvider} that exposes the annotated methods of
	 *         the given services.
	 */
	public ToolCallbackProvider weatherTools(WeatherService weatherService, CourseService courseService) {
		return MethodToolCallbackProvider.builder().toolObjects(weatherService, courseService).build();
	}
}
