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
public class UserHealthSyncRequestDTO {

	private Long userId;

	private String date;

	private String category;

	private String data;

	private List<String> dates;

	private List<String> sources;

}
