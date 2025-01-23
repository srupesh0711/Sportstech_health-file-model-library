package com.sportstech.model.healthfile.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FitbitLevelDataObject {

	// @JsonSerialize(using = InstantMillisecondSerializer.class)
	// @JsonDeserialize(using = InstantMillisecondDeserializer.class)
	private String dateTime;

	private String level;

	private long seconds;

}
