package com.sportstech.model.healthfile.oura.rawData;

import java.time.OffsetDateTime;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.healthfile.oura.DataTypes;
import com.sportstech.model.healthfile.oura.EventTypes;
import com.sportstech.model.user.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

/**
 * Entity for storing raw Oura API response data with upsert capability.
 * Uses a composite key of (userId, objectId) to enable upsert operations.
 */
@Entity
@Table(name = "oura_raw_data")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OuraRawData{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "oura_user_id")
    private String ouraUserId;

    @Column(name = "object_id")
    private String objectId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "raw_data", columnDefinition = "jsonb")
    private String rawData;

    @Column(name = "data_type")
    @Enumerated(EnumType.STRING)
    private DataTypes dataType;

    @Column(name = "event_type")
    @Enumerated(EnumType.STRING)
    private EventTypes eventTypes;

    @Column(name = "event_time_utc")
    private OffsetDateTime eventTimeUTC;
    }
