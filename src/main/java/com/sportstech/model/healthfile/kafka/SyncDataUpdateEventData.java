package com.sportstech.model.healthfile.kafka;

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

}
