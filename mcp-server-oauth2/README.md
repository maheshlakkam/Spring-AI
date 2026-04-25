# MCP Server Application

## Overview
The **MCP Server Application** is a Spring Boot application that integrates with the **Model Context Protocol (MCP)** framework.  
It exposes AI-driven tools such as:

- **WeatherService** → Provides weather details for a given location.
- **CourseService** → Provides course details for supported courses.

These services are registered as MCP tools and can be invoked externally by AI clients or other systems that support MCP.

---

## Features
- ✅ Built with **Spring Boot** for easy configuration and deployment.
- ✅ Integrates with **Spring AI Tooling** via `ToolCallbackProvider`.
- ✅ Exposes annotated methods from `WeatherService` and `CourseService` as MCP tools.
- ✅ Secured with **OAuth2 Authorization Server** and **JWT-based Resource Server**.
- ✅ CSRF disabled (API-friendly) and CORS enabled.

---

## Getting Started

### Prerequisites
- Java 17+
- Maven or Gradle

### Running the Application
You can run the application using Maven:

```bash
mvn spring-boot:run
