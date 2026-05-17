package com.github.kirksc1.dnd.npc;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Represents a complete NPC stat block and descriptive profile.
 */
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

	/**
	 * Returns the NPC name.
	 *
	 * @return the NPC name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the NPC name.
	 *
	 * @param name the NPC name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Returns the NPC description.
	 *
	 * @return the NPC description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets the NPC description.
	 *
	 * @param description the NPC description
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * Returns the NPC's basic information.
	 *
	 * @return the basic information
	 */
	public BasicInformation getBasicInformation() {
		return basicInformation;
	}

	/**
	 * Sets the NPC's basic information.
	 *
	 * @param basicInformation the basic information
	 */
	public void setBasicInformation(BasicInformation basicInformation) {
		this.basicInformation = basicInformation;
	}

	/**
	 * Returns the NPC's combat statistics.
	 *
	 * @return the combat statistics
	 */
	public CombatStatistics getCombatStatistics() {
		return combatStatistics;
	}

	/**
	 * Sets the NPC's combat statistics.
	 *
	 * @param combatStatistics the combat statistics
	 */
	public void setCombatStatistics(CombatStatistics combatStatistics) {
		this.combatStatistics = combatStatistics;
	}

	/**
	 * Returns the NPC's ability scores.
	 *
	 * @return the ability scores
	 */
	public AbilityScores getAbilityScores() {
		return abilityScores;
	}

	/**
	 * Sets the NPC's ability scores.
	 *
	 * @param abilityScores the ability scores
	 */
	public void setAbilityScores(AbilityScores abilityScores) {
		this.abilityScores = abilityScores;
	}

	/**
	 * Returns the NPC's skills.
	 *
	 * @return the skills
	 */
	public List<String> getSkills() {
		return skills;
	}

	/**
	 * Sets the NPC's skills.
	 *
	 * @param skills the skills
	 */
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

	/**
	 * Returns the NPC's senses.
	 *
	 * @return the senses
	 */
	public List<String> getSenses() {
		return senses;
	}

	/**
	 * Sets the NPC's senses.
	 *
	 * @param senses the senses
	 */
	public void setSenses(List<String> senses) {
		this.senses = senses;
	}

	/**
	 * Returns the NPC's languages.
	 *
	 * @return the languages
	 */
	public List<String> getLanguages() {
		return languages;
	}

	/**
	 * Sets the NPC's languages.
	 *
	 * @param languages the languages
	 */
	public void setLanguages(List<String> languages) {
		this.languages = languages;
	}

	/**
	 * Returns the NPC's traits.
	 *
	 * @return the traits
	 */
	public List<NamedDescription> getTraits() {
		return traits;
	}

	/**
	 * Sets the NPC's traits.
	 *
	 * @param traits the traits
	 */
	public void setTraits(List<NamedDescription> traits) {
		this.traits = traits;
	}

	/**
	 * Returns the NPC's actions.
	 *
	 * @return the actions
	 */
	public List<NamedDescription> getActions() {
		return actions;
	}

	/**
	 * Sets the NPC's actions.
	 *
	 * @param actions the actions
	 */
	public void setActions(List<NamedDescription> actions) {
		this.actions = actions;
	}
}
