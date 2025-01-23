package com.sportstech.model.healthfile.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppleSleepDataDetails {

	private long startDate;

	private long endDate;

	private String sleepStage;

	private long totalSleepInSec;

}
