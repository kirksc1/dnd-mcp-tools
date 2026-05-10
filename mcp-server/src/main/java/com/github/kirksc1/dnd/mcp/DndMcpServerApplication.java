package com.github.kirksc1.dnd.mcp;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.github.kirksc1.dnd.mcp.npc.NpcConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import({NpcConfig.class})
public class DndMcpServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DndMcpServerApplication.class, args);
	}

	@Bean
	public ObjectMapper yamlObjectMapper() {
		return new ObjectMapper(new YAMLFactory());
	}
}
