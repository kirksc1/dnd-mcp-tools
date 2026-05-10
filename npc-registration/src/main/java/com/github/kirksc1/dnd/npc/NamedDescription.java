package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
		"name",
		"description"
})
public class NamedDescription {

	private String name;

	private String description;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
