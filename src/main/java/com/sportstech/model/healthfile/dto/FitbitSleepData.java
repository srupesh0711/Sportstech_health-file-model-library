package com.sportstech.model.healthfile.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FitbitSleepData {

	private Date dateOfSleep;

	private long duration;

	private int efficiency;

	// @JsonSerialize(using = InstantMillisecondSerializer.class)
	// @JsonDeserialize(using = InstantMillisecondDeserializer.class)
	private String endTime;

	private int infoCode;

	private boolean isMainSleep;

	private FitbitSleepLevels levels;

	private long logId;

	private String logType;

	private int minutesAfterWakeup;

	private int minutesAsleep;

	private int minutesAwake;

	private int minutesToFallAsleep;

	// @JsonSerialize(using = InstantMillisecondSerializer.class)
	// @JsonDeserialize(using = InstantMillisecondDeserializer.class)
	private String startTime;

	private int timeInBed;

	private String type;

}
