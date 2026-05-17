package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Represents an NPC's six Dungeons and Dragons ability scores.
 */
@JsonPropertyOrder({
		"STR",
		"DEX",
		"CON",
		"INT",
		"WIS",
		"CHA"
})
public class AbilityScores {

	@JsonProperty("STR")
	private String str;

	@JsonProperty("DEX")
	private String dex;

	@JsonProperty("CON")
	private String con;

	@JsonProperty("INT")
	private String intelligence;

	@JsonProperty("WIS")
	private String wis;

	@JsonProperty("CHA")
	private String cha;

	/**
	 * Returns the Strength score.
	 *
	 * @return the Strength score
	 */
	public String getStr() {
		return str;
	}

	/**
	 * Sets the Strength score.
	 *
	 * @param str the Strength score
	 */
	public void setStr(String str) {
		this.str = str;
	}

	/**
	 * Returns the Dexterity score.
	 *
	 * @return the Dexterity score
	 */
	public String getDex() {
		return dex;
	}

	/**
	 * Sets the Dexterity score.
	 *
	 * @param dex the Dexterity score
	 */
	public void setDex(String dex) {
		this.dex = dex;
	}

	/**
	 * Returns the Constitution score.
	 *
	 * @return the Constitution score
	 */
	public String getCon() {
		return con;
	}

	/**
	 * Sets the Constitution score.
	 *
	 * @param con the Constitution score
	 */
	public void setCon(String con) {
		this.con = con;
	}

	/**
	 * Returns the Intelligence score.
	 *
	 * @return the Intelligence score
	 */
	public String getIntelligence() {
		return intelligence;
	}

	/**
	 * Sets the Intelligence score.
	 *
	 * @param intelligence the Intelligence score
	 */
	public void setIntelligence(String intelligence) {
		this.intelligence = intelligence;
	}

	/**
	 * Returns the Wisdom score.
	 *
	 * @return the Wisdom score
	 */
	public String getWis() {
		return wis;
	}

	/**
	 * Sets the Wisdom score.
	 *
	 * @param wis the Wisdom score
	 */
	public void setWis(String wis) {
		this.wis = wis;
	}

	/**
	 * Returns the Charisma score.
	 *
	 * @return the Charisma score
	 */
	public String getCha() {
		return cha;
	}

	/**
	 * Sets the Charisma score.
	 *
	 * @param cha the Charisma score
	 */
	public void setCha(String cha) {
		this.cha = cha;
	}
}
