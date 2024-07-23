package com.sportstech.model.healthfile.kafka;

import com.sportstech.model.healthfile.dto.AppleWatchActivities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AppleWatchDataSyncEventData {

	private AppleWatchActivities appleWatchData;

}
