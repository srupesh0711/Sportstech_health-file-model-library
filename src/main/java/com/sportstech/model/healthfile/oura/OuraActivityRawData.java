package com.sportstech.model.healthfile.oura;

import com.sportstech.model.user.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;

import java.time.Instant;
import java.time.OffsetDateTime;

/**
 * Entity class for storing aggregated activity data from Oura ring.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "oura_activity_raw_data")
public class OuraActivityRawData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "object_id", nullable = false)
    private String objectId;

    @Column(name = "class_5_min")
    private String class5Min;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "oura_user_id")
    private String ouraUserId;

    @Column(name = "activity_date", nullable = false, columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private OffsetDateTime activityDateTime;

    @Column(name = "original_offset")
    private String originalOffset;

    @Column(name = "total_steps")
    private Integer totalSteps;

    @Column(name = "active_calories")
    private Double activeCalories;

    @Column(name = "equivalent_walking_distance")
    private Double equivalentWalkingDistance;

    @Column(name = "created_at")
    private Instant createdAt;

}
