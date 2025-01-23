package com.sportstech.model.healthfile.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SleepDataDTO {

	private Date date;

	private long duration;

	private String startTime;

	private String endTime;

	private long startTimeOffset;

}
