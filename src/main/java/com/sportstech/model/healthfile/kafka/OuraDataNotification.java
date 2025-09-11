package com.sportstech.model.healthfile.kafka;

import java.time.OffsetDateTime;

import com.sportstech.model.healthfile.oura.DataTypes;
import com.sportstech.model.healthfile.oura.EventTypes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder 
public class OuraDataNotification {
    private String notificationId;
    private String ouraDeviceid;
    private EventTypes eventType;
    private DataTypes dataType;
    private String objectId;
    private OffsetDateTime eventTime;
}
