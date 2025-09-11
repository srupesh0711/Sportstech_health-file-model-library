package com.sportstech.model.healthfile.oura;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.serializer.OffsetDateTimeDeserializer;
import com.sportstech.serializer.OffsetDateTimeSerializer;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

/**
 * Entity representing Oura webhook notifications.
 * Maps to the oura_webhook_notifications table in the database.
 */
@Entity
@Table(name = "oura_webhook_notifications")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class OuraWebhookNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "oura_device_id", nullable = false)
    private OuraDevice ouraDevice;

    @Column(name = "notification_id", nullable = false)
    private String notificationId;

    @Column(name = "oura_user_id")
    private String ouraUserId;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false)
    private EventTypes eventType;

    @Enumerated(EnumType.STRING)
    @Column(name = "data_type", nullable = false)
    private DataTypes dataType;

    @Column(name = "event_time", nullable = false)
    @JsonSerialize(using = OffsetDateTimeSerializer.class)
    @JsonDeserialize(using = OffsetDateTimeDeserializer.class)
    private OffsetDateTime eventTime;

    @Builder.Default
    @Column(name = "processed", nullable = false)
    private Boolean processed = false;

    @Builder.Default
    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();
}
