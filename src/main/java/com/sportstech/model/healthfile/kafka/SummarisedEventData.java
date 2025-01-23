package com.sportstech.model.healthfile.kafka;

import java.util.ArrayList;
import java.util.List;

import com.sportstech.model.healthfile.dto.SleepDataDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SummarisedEventData {

	private Long userId;

	private String source;

	private String sourceType;

	@Builder.Default
	private boolean localTime = false; // if false timeZone should be set, if true localDateTime will be considered

	private Long time; // if localTime false

	private String localDateTime; // if localTime true

	private String timeZone; // if localTime false

	@Builder.Default
	private Long duration = 0l;

	@Builder.Default
	private Double calories = 0d;

	@Builder.Default
	private Long steps = 0l;

	@Builder.Default
	private Double distance = 0.0d;

	@Builder.Default
	private Double heartRate = 0d;

	@Builder.Default
	private Double heartRateVariability = 0d;

	@Builder.Default
	private Double restingHeartRate = 0d;

	@Builder.Default
	private List<SleepDataDTO> sleepData = new ArrayList<>();

	@Builder.Default
	private Double BMI = 0.0d;

	@Builder.Default
	private Double weight = 0.0d;

}
