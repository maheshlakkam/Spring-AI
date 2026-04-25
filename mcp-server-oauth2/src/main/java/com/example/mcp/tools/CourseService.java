package com.example.mcp.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

/**
 * The {@code CourseService} class provides functionality to retrieve details
 * about specific courses. This service is integrated with the Model Context
 * Protocol (MCP) framework, allowing external tools to query course information
 * by name.
 *
 * @author
 * @version 1.0
 */
@Service
public class CourseService {
	private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

	/**
	 * Retrieves course details based on the provided course name.
	 * <p>
	 * This method is exposed as an MCP tool, allowing external systems to call it
	 * directly. It logs the incoming request and returns a description of the
	 * course if recognized.
	 * </p>
	 *
	 * @param courseName the name of the course to look up. Supported values are:
	 * 
	 * @return a {@code String} containing the course description.
	 */
	@McpTool(description = "Get course details by course name")
	public String getCourseDetails(@McpToolParam(description = "Course name") String courseName) {
		logger.info("MCP Server Course Tool is called with {}", courseName);
		// Replace with with DB lookup/API Calls/other sources
		if ("Spring AI".equalsIgnoreCase(courseName)) {
			return "Spring AI is a framework for integrating AI models with Spring applications.";
		} else if ("MCP".equalsIgnoreCase(courseName)) {
			return "MCP (Model Context Protocol) standardizes AI-to-tool communication.";
		}
		return "Course not found.";
	}
}
