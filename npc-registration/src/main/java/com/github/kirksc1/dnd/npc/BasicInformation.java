package com.github.kirksc1.dnd.npc;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getAlignment() {
		return alignment;
	}

	public void setAlignment(String alignment) {
		this.alignment = alignment;
	}

	public String getChallengeRating() {
		return challengeRating;
	}

	public void setChallengeRating(String challengeRating) {
		this.challengeRating = challengeRating;
	}
}
