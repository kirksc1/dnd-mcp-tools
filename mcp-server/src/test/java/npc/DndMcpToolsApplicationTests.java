package npc;

import com.github.kirksc1.dnd.mcp.DndMcpServerApplication;
import com.github.kirksc1.dnd.mcp.npc.NpcRegistry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest(classes = {DndMcpServerApplication.class})
class DndMcpToolsApplicationTests {

	@Autowired
	private NpcRegistry registry;

	@Test
	void contextLoads() {
		System.out.print(new ObjectMapper().valueToTree(registry.getNpc(null, "Goblin Warrior")).toPrettyString());
		System.out.print(new ObjectMapper().valueToTree(registry.getNpc("default", "Goblin Shaman")).toPrettyString());
	}
}
