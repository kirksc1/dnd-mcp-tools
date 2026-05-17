# dnd-mcp-tools

An Model Context Protocol server for use with Generative AI that can serve up
the following Dungeons & Dragon information
- General NPCs
- Module-specific NPCs

## Technology Stack

- Java 21
- Gradle
- Spring Boot 4.0.6
- Spring AI 2.0.0-M5
- MCP server over Streamable HTTP via `spring-ai-starter-mcp-server-webmvc`

## Run

Install a JDK, then run:

```powershell
.\gradlew.bat bootRun
```

The server starts on port `8080` and exposes the Spring AI MCP Streamable HTTP transport.

## Getting Started

### Starting the Server
Start the server with the following command:
```shell
java -jar mcp-server-{version}.jar --dnd.content-root={content-root}
```
- **NOTE: Assumes this is started from the directory containing the mcp-server JAR.**
- **NOTE: Other aspects of the server can be altered using additional SpringBoot properties, such
as server.port (example. --server.port=8001)**

where...
- {version} : the version of the server you have available
- {content-root} : the root directory of your content (defaults to the directory where the server is started)

### Connecting an LLM
Your favorite LLM will need access to the HTTP Streaming endpoint of the server (with default configruation).
```shell
http://localhost:8080/api/mcp
```

### NPCs
NPCs can be registered through each of the following methods.
1. NPCs can be bundled within a SpringBoot autoconfigurable library with an implementation of a NpcProvider.
2. NPC data can be stored within the content root (configured via the dnd.content-root property)
   a. General DnD NPCs can be stored within {content-root}/npc/dnd
3. b. Module-specific NPCs can be stored within {content-root}/npc/{module-name}



