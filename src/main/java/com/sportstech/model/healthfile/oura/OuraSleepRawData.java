package com.sportstech.model.healthfile.oura;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

import com.sportstech.model.user.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "oura_sleep_raw_data")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OuraSleepRawData {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "oura_device_id", nullable = false)
    private OuraDevice ouraDevice;

    @Column(name = "oura_user_id", nullable = false)
    private String ouraUserId;
    
    @Column(name = "object_id", nullable = false)
    private String objectId;

    @Column(name = "day", nullable = false)
    private LocalDate day;

    @Column(name = "average_heart_rate")
    private Double averageHeartRate;

    @Column(name = "average_hrv")
    private Double averageHrv;

    @Column(name = "bedtime_start")
    private LocalDateTime bedtimeStart;

    @Column(name = "bedtime_end")
    private LocalDateTime bedtimeEnd;

    @Column(name = "total_sleep_duration_in_sec")
    private Integer totalSleepDurationInSec;

    @Column(name = "bedtime_start_offset")
    private String bedStartTimeOffset;

    @Column(name= "bedtime_end_offset")
    private String bedEndTimeOffset;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

}
    