package com.sportstech.model.healthfile.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FitbitSleepSummary {

	private FitbitSummaryStages stages;

	private int totalMinutesAsleep;

	private int totalSleepRecords;

	private int totalTimeInBed;

}
