package com.sportstech.model.healthfile.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FitbitLevelSummaryObject {

	private int count;

	private int minutes;

}
