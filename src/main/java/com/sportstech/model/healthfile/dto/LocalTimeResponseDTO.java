package com.sportstech.model.healthfile.dto;

import java.time.LocalDateTime;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LocalTimeResponseDTO {

	private Date date;

	private String formattedTime;

	private LocalDateTime localDateTime;

}
