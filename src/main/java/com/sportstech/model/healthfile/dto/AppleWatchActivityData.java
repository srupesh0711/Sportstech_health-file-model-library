package com.sportstech.model.healthfile.dto;

import java.time.Instant;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.config.serializer.InstantMillisecondDeserializer;
import com.sportstech.config.serializer.InstantMillisecondSerializer;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppleWatchActivityData {

	private String activityName;

	private String source;

	@Builder.Default
	private Long steps = 0l;

	@Builder.Default
	private Double calories = 0d;

	@Builder.Default
	private Double bpm = 0d;

	@Builder.Default
	private Long duration = 0l;

	@Builder.Default
	private Double distance = 0d;

	@Builder.Default
	private Double speed = 0d;

	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	private Instant startTime;

	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	private Instant endTime;

	private String logId;

}
