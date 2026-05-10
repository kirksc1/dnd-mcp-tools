package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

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

	public String getStr() {
		return str;
	}

	public void setStr(String str) {
		this.str = str;
	}

	public String getDex() {
		return dex;
	}

	public void setDex(String dex) {
		this.dex = dex;
	}

	public String getCon() {
		return con;
	}

	public void setCon(String con) {
		this.con = con;
	}

	public String getIntelligence() {
		return intelligence;
	}

	public void setIntelligence(String intelligence) {
		this.intelligence = intelligence;
	}

	public String getWis() {
		return wis;
	}

	public void setWis(String wis) {
		this.wis = wis;
	}

	public String getCha() {
		return cha;
	}

	public void setCha(String cha) {
		this.cha = cha;
	}
}
