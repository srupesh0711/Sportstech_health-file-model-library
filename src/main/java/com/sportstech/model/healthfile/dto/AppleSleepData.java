package com.sportstech.model.healthfile.dto;

import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppleSleepData {

	private Date date;

	private long totalSleepInSec;

	private List<AppleSleepDataDetails> details;

}
