package com.sportstech.model.healthfile.dto;

import java.util.List;

import com.sportstech.model.healthfile.kafka.SummarisedEventData;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SummarisedAvgDTO {

	private List<SummarisedEventData> data;

}
