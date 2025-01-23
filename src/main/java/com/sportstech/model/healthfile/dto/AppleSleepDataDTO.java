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
public class AppleSleepDataDTO {

	private String source;

	private String sourceType;

	private List<AppleSleepData> data;

}
