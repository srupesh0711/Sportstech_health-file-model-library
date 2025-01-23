package com.sportstech.model.healthfile.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FitbitLevelSummary {

	private FitbitLevelSummaryObject asleep;

	private FitbitLevelSummaryObject awake;

	private FitbitLevelSummaryObject restless;

}
