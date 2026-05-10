package com.github.kirksc1.dnd.mcp.npc;

import com.github.kirksc1.dnd.npc.Npc;
import com.github.kirksc1.dnd.npc.NpcProvider;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NpcRegistry {

	public static final String DEFAULT_SCOPE = "dnd";

	private List<NpcProvider> providers = new ArrayList<>();

	public NpcRegistry(List<NpcProvider> providers) {
		Assert.notNull(providers, "The NpcProvider List provided is null");

		this.providers.addAll(providers);
	}

	@McpTool(name = "get_npc", description = "Get the specified NPC and its details from the catalog, within an optional scope such as a module or chapter")
	public Npc getNpc(
			@McpToolParam(description = "Scope of the NPC to retrieve", required = false) String scope,
			@McpToolParam(description = "Name of the NPC to retrieve", required = true)	String name
	) {
		Optional<Npc> optNpc = getNpcWithScope(scope, name);
		if (optNpc.isEmpty()) {
			optNpc = getNpcWithScope(DEFAULT_SCOPE, name);
		}

		return optNpc.orElse(null);
	}

	private Optional<Npc> getNpcWithScope(String scope, String name) {
		Optional<Npc> retVal = Optional.empty();

		for (NpcProvider provider : providers) {
			retVal = provider.get(scope, name);
			if (!retVal.isEmpty()) {
				break;
			}
		}

		return retVal;
	}

}
