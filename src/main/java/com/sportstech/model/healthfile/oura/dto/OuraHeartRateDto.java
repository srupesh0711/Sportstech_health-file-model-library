package com.sportstech.model.healthfile.oura.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

/**
 * DTO for Oura heart rate data points.
 * Represents a single heart rate measurement from Oura ring.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OuraHeartRateDto {
    
    /**
     * Heart rate in beats per minute (BPM)
     */
    private Integer bpm;
    
    /**
     * Source of the heart rate measurement (e.g., 'awake', 'sleep')
     */
    private String source;
    
    /**
     * Timestamp of the heart rate measurement
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ssXXX")
    private OffsetDateTime timestamp;
    
    /**
     * Converts the timestamp to a specific timezone
     * @param timezoneId The timezone ID (e.g., "Asia/Kolkata")
     * @return The timestamp converted to the specified timezone
     */
    public OffsetDateTime getTimestampInTimezone(String timezoneId) {
        if (timestamp == null) {
            return null;
        }
        return timestamp.atZoneSameInstant(ZoneId.of(timezoneId)).toOffsetDateTime();
    }
}

/**
 * Wrapper class for a list of Oura heart rate data points.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
class OuraHeartRateListDto {
    private List<OuraHeartRateDto> heartRates;
}
