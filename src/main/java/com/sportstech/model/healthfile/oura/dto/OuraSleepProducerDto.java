package com.sportstech.model.healthfile.oura.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class OuraSleepProducerDto {

    private Long userId;
    private String source;
    private String sourceType;
    private boolean localTime;
    private String bedStartTime;
    private String bedEndTime;
    private Long sleepDurationInSec;
    private Double averageHrv;
    private Double restingHeartRate;
    private String sleepDay;

}
