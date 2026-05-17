package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Holds the basic descriptive classification for an NPC.
 */
@JsonPropertyOrder({
		"type",
		"alignment",
		"challenge_rating"
})
public class BasicInformation {

	private String type;

	private String alignment;

	@JsonProperty("challenge_rating")
	private String challengeRating;

	/**
	 * Returns the NPC type.
	 *
	 * @return the NPC type
	 */
	public String getType() {
		return type;
	}

	/**
	 * Sets the NPC type.
	 *
	 * @param type the NPC type
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * Returns the NPC alignment.
	 *
	 * @return the NPC alignment
	 */
	public String getAlignment() {
		return alignment;
	}

	/**
	 * Sets the NPC alignment.
	 *
	 * @param alignment the NPC alignment
	 */
	public void setAlignment(String alignment) {
		this.alignment = alignment;
	}

	/**
	 * Returns the challenge rating.
	 *
	 * @return the challenge rating
	 */
	public String getChallengeRating() {
		return challengeRating;
	}

	/**
	 * Sets the challenge rating.
	 *
	 * @param challengeRating the challenge rating
	 */
	public void setChallengeRating(String challengeRating) {
		this.challengeRating = challengeRating;
	}
}
