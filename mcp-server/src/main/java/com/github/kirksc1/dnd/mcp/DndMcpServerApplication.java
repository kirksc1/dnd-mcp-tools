package com.github.kirksc1.dnd.mcp;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.github.kirksc1.dnd.mcp.npc.NpcConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;

/**
 * Spring Boot entry point for the Dungeons and Dragons MCP tools server.
 */
@SpringBootApplication
@Import({NpcConfig.class})
public class DndMcpServerApplication {

	/**
	 * Starts the MCP server application.
	 *
	 * @param args command-line arguments supplied to Spring Boot
	 */
	public static void main(String[] args) {
		SpringApplication.run(DndMcpServerApplication.class, args);
	}

	/**
	 * Creates the Jackson mapper used for YAML content.
	 *
	 * @return an object mapper backed by a YAML factory
	 */
	@Bean
	public ObjectMapper yamlObjectMapper() {
		return new ObjectMapper(new YAMLFactory());
	}
}
