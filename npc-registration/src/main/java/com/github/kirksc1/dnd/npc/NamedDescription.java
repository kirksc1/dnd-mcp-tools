package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Represents a named NPC trait, action, or other descriptive entry.
 */
@JsonPropertyOrder({
		"name",
		"description"
})
public class NamedDescription {

	private String name;

	private String description;

	/**
	 * Returns the entry name.
	 *
	 * @return the entry name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the entry name.
	 *
	 * @param name the entry name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Returns the entry description.
	 *
	 * @return the entry description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets the entry description.
	 *
	 * @param description the entry description
	 */
	public void setDescription(String description) {
		this.description = description;
	}
}
