package com.example.mcp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class McpClientApplication {

	private static final Logger logger = LoggerFactory.getLogger(McpClientApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(McpClientApplication.class, args);
	}

	/**
	 * Defines a {@link CommandLineRunner} bean that executes after the application
	 * context is initialized.
	 * <p>
	 * This runner retrieves tool callbacks from the
	 * {@link SyncMcpToolCallbackProvider}, configures a {@link ChatClient} with
	 * those tools, and sends a sample prompt ("MCP") to demonstrate tool usage. The
	 * response is printed to the console.
	 * </p>
	 *
	 * @param toolCallbackProvider the provider that supplies MCP tool callbacks.
	 * @param chatClientBuilder    the builder used to construct a
	 *                             {@link ChatClient}.
	 * @return a {@link CommandLineRunner} that executes the MCP client logic.
	 */
	@Bean
	CommandLineRunner commandLineRunner(SyncMcpToolCallbackProvider toolCallbackProvider,
			ChatClient.Builder chatClientBuilder) {
		return args -> {
			ToolCallback[] toolCallbacks = toolCallbackProvider.getToolCallbacks();
			ChatClient chatClient = chatClientBuilder.defaultToolCallbacks(toolCallbacks).build();
			String response = chatClient.prompt("MCP").call().content();
			logger.info(response);
		};
	}
}
