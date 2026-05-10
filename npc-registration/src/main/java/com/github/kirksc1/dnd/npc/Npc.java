package com.github.kirksc1.dnd.npc;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
		"name",
		"description",
		"basic_information",
		"combat_statistics",
		"ability_scores",
		"skills",
		"senses",
		"languages",
		"traits",
		"actions"
})
public class Npc {

	private String name;

	private String description;

	@JsonProperty("basic_information")
	private BasicInformation basicInformation;

	@JsonProperty("combat_statistics")
	private CombatStatistics combatStatistics;

	@JsonProperty("ability_scores")
	private AbilityScores abilityScores;

	private List<String> skills = new ArrayList<>();

	private List<String> senses = new ArrayList<>();

	private List<String> languages = new ArrayList<>();

	private List<NamedDescription> traits = new ArrayList<>();

	private List<NamedDescription> actions = new ArrayList<>();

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

	public BasicInformation getBasicInformation() {
		return basicInformation;
	}

	public void setBasicInformation(BasicInformation basicInformation) {
		this.basicInformation = basicInformation;
	}

	public CombatStatistics getCombatStatistics() {
		return combatStatistics;
	}

	public void setCombatStatistics(CombatStatistics combatStatistics) {
		this.combatStatistics = combatStatistics;
	}

	public AbilityScores getAbilityScores() {
		return abilityScores;
	}

	public void setAbilityScores(AbilityScores abilityScores) {
		this.abilityScores = abilityScores;
	}

	public List<String> getSkills() {
		return skills;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

	public List<String> getSenses() {
		return senses;
	}

	public void setSenses(List<String> senses) {
		this.senses = senses;
	}

	public List<String> getLanguages() {
		return languages;
	}

	public void setLanguages(List<String> languages) {
		this.languages = languages;
	}

	public List<NamedDescription> getTraits() {
		return traits;
	}

	public void setTraits(List<NamedDescription> traits) {
		this.traits = traits;
	}

	public List<NamedDescription> getActions() {
		return actions;
	}

	public void setActions(List<NamedDescription> actions) {
		this.actions = actions;
	}
}
