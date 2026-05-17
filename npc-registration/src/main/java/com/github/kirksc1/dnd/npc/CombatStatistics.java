package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Holds combat-facing statistics for an NPC.
 */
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

	/**
	 * Returns the armor class.
	 *
	 * @return the armor class
	 */
	public String getArmorClass() {
		return armorClass;
	}

	/**
	 * Sets the armor class.
	 *
	 * @param armorClass the armor class
	 */
	public void setArmorClass(String armorClass) {
		this.armorClass = armorClass;
	}

	/**
	 * Returns the hit points.
	 *
	 * @return the hit points
	 */
	public String getHitPoints() {
		return hitPoints;
	}

	/**
	 * Sets the hit points.
	 *
	 * @param hitPoints the hit points
	 */
	public void setHitPoints(String hitPoints) {
		this.hitPoints = hitPoints;
	}

	/**
	 * Returns the initiative value.
	 *
	 * @return the initiative value
	 */
	public String getInitiative() {
		return initiative;
	}

	/**
	 * Sets the initiative value.
	 *
	 * @param initiative the initiative value
	 */
	public void setInitiative(String initiative) {
		this.initiative = initiative;
	}

	/**
	 * Returns the speed.
	 *
	 * @return the speed
	 */
	public String getSpeed() {
		return speed;
	}

	/**
	 * Sets the speed.
	 *
	 * @param speed the speed
	 */
	public void setSpeed(String speed) {
		this.speed = speed;
	}
}
