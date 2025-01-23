package com.sportstech.model.healthfile.kafka;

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
@AllArgsConstructor
@NoArgsConstructor
public class SyncDataUpdateEventData {

	private Long userId;

	private String deviceName;

	private String syncStatus;

	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	private Instant syncedTime;

}
