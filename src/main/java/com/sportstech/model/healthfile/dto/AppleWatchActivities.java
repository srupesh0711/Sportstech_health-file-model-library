package com.sportstech.model.healthfile.dto;

import java.util.List;

import com.sportstech.model.healthfile.AppleWatchActivityLog;
import com.sportstech.model.healthfile.AppleWatchDailyMetrics;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppleWatchActivities {

	private List<AppleWatchActivityLog> activities;

	private List<AppleWatchDailyMetrics> metrics;

	private List<AppleSleepDataDTO> sleep;

}
