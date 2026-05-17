package com.github.kirksc1.dnd.mcp.npc;

import com.github.kirksc1.dnd.IdentifierNormalizer;
import com.github.kirksc1.dnd.npc.Npc;
import com.github.kirksc1.dnd.npc.NpcProvider;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * MCP-facing registry that resolves NPCs across configured providers with default-scope fallback.
 */
public class NpcRegistry {

	public static final String DEFAULT_SCOPE = "dnd";

	private final List<NpcProvider> providers = new ArrayList<>();
	private final IdentifierNormalizer normalizer;

	/**
	 * Creates an NPC registry backed by the supplied providers.
	 *
	 * @param providers the providers to query for NPCs
	 * @param normalizer the normalizer used for incoming lookup parameters
	 */
	public NpcRegistry(List<NpcProvider> providers, IdentifierNormalizer normalizer) {
		Assert.notNull(providers, "The NpcProvider List provided is null");

		this.providers.addAll(providers);
		this.normalizer = normalizer;
	}

	/**
	 * Looks up an NPC by optional scope and required name.
	 *
	 * @param scope the requested NPC scope, or {@code null} to search without an explicit scope first
	 * @param name the NPC name to retrieve
	 * @return the matching NPC, or {@code null} when none is found
	 */
	@McpTool(name = "get_npc", description = "Get the specified NPC and its details from the catalog, within an optional scope such as a module or chapter")
	public Npc getNpc(
			@McpToolParam(description = "Scope of the NPC to retrieve", required = false) String scope,
			@McpToolParam(description = "Name of the NPC to retrieve", required = true)	String name
	) {

		scope = normalizer.normalize(scope);
		name = normalizer.normalize(name);

		Optional<Npc> optNpc = getNpcWithScope(scope, name);
		if (optNpc.isEmpty()) {
			optNpc = getNpcWithScope(DEFAULT_SCOPE, name);
		}

		return optNpc.orElse(null);
	}

	/**
	 * Queries providers for the first NPC matching a normalized scope and name.
	 *
	 * @param scope the normalized scope to search
	 * @param name the normalized NPC name to search for
	 * @return the first matching NPC, or an empty optional when none is found
	 */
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
