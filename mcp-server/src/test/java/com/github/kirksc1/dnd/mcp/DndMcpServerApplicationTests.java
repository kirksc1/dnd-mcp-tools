package com.github.kirksc1.dnd.mcp;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DndMcpServerApplicationTests {

	@Test
	void yamlObjectMapperReadsYamlContent() throws Exception {
		ObjectMapper objectMapper = new DndMcpServerApplication().yamlObjectMapper();

		JsonNode jsonNode = objectMapper.readTree("""
				name: Test NPC
				basic_information:
				  challenge_rating: 1/4
				""");

		assertEquals("Test NPC", jsonNode.get("name").asText());
		assertEquals("1/4", jsonNode.get("basic_information").get("challenge_rating").asText());
	}
}
