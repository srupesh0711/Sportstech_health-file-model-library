package com.sportstech.model.healthfile.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FitbitSleep {

	private List<FitbitSleepData> sleep;

	private FitbitSleepSummary summary;

}
