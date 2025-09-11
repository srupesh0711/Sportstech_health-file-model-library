package com.sportstech.model.healthfile.oura.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

/**
 * DTO for Oura daily activity data.
 * Contains the essential fields from Oura's daily activity data.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OuraDailyActivityDto {
    
    /**
     * 5-minute activity classification string
     */
    @JsonProperty("class_5_min")
    private String class5Min;
    
    /**
     * Active calories burned in kilocalories
     */
    @JsonProperty("active_calories")
    private Double activeCalories;
    
    /**
     * Timestamp of the activity data
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ssXXX")
    private OffsetDateTime timestamp;
    
    /**
     * Gets the timezone ID from the timestamp (e.g., "+05:30")
     * @return The timezone ID as a string
     */
    public String getTimezoneId() {
        if (timestamp == null) {
            return null;
        }
        ZoneOffset offset = timestamp.getOffset();
        return "GMT" + (offset.getTotalSeconds() == 0 ? "" : offset.toString());
    }
    
    /**
     * Converts the timestamp to a specific timezone
     * @param timezoneId The target timezone ID (e.g., "Asia/Kolkata")
     * @return The timestamp converted to the specified timezone
     */
    public OffsetDateTime getTimestampInTimezone(String timezoneId) {
        if (timestamp == null) {
            return null;
        }
        return timestamp.atZoneSameInstant(ZoneId.of(timezoneId)).toOffsetDateTime();
    }
    
    /**
     * Total number of steps
     */
    private Integer steps;
    
    /**
     * Equivalent walking distance in meters
     */
    @JsonProperty("equivalent_walking_distance")
    private Double equivalentDistance;
}
