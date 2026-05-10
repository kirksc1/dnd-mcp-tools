package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
		"armor_class",
		"hit_points",
		"initiative",
		"speed"
})
public class CombatStatistics {

	@JsonProperty("armor_class")
	private String armorClass;

	@JsonProperty("hit_points")
	private String hitPoints;

	private String initiative;

	private String speed;

	public String getArmorClass() {
		return armorClass;
	}

	public void setArmorClass(String armorClass) {
		this.armorClass = armorClass;
	}

	public String getHitPoints() {
		return hitPoints;
	}

	public void setHitPoints(String hitPoints) {
		this.hitPoints = hitPoints;
	}

	public String getInitiative() {
		return initiative;
	}

	public void setInitiative(String initiative) {
		this.initiative = initiative;
	}

	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}
}
