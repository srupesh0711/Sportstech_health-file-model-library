package com.sportstech.model.healthfile.oura;

import com.sportstech.model.user.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "oura_aggregated_data")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OuraAggregatedData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "oura_user_id", nullable = false)
    private String ouraId;

    @Column(name = "activity_date", nullable = false)
    private LocalDateTime activityDate;

    @Column(name = "workout_duration_in_seconds")
    private Long workoutDurationInSeconds; 

    @Builder.Default
    @Column(name = "active_calories")
    private Double activeCalories = 0.0;

    @Builder.Default
    @Column(name = "equivalent_walking_distance")
    private Double equivalentWalkingDistance = 0.0;

    @Builder.Default
    @Column(name = "steps")
    private Integer steps = 0;

    @Builder.Default
    @Column(name = "heart_rate")
    private Integer heartRate = 0;
}
