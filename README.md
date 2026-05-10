# dnd-mcp-tools

A default Gradle/Spring Boot MCP server using Spring AI.

## Stack

- Java 17
- Gradle
- Spring Boot 3.5.14
- Spring AI 1.1.5
- MCP server over Streamable HTTP via `spring-ai-starter-mcp-server-webmvc`

## Run

Install a JDK, then run:

```powershell
.\gradlew.bat bootRun
```

The server starts on port `8080` and exposes the Spring AI MCP Streamable HTTP transport.

## Included Tools

- `roll_dice`: rolls tabletop dice notation such as `d20`, `2d6`, or `4d6+2`.
- `ability_modifier`: calculates a Dungeons and Dragons ability modifier from an ability score.
