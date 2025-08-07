package com.sportstech.model.healthfile.fitbit;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.user.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "fitbit_aggregated_data")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class FitbitAggregatedData extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long Id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@ManyToOne
	private User user;

	@Column(name = "fitbit_user_id")
	@JsonView(value = { Views.Base.class })
	private String fitbitUserId;

	@Column(name = "local_date_time")
	@JsonView(value = { Views.Base.class })
	private LocalDateTime localDataTime;

	@Column(name = "start_time_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long startTimeInSeconds;

	@Column(name = "start_time_offset_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long startTimeOffsetInSeconds;

	@Column(name = "active_kilo_calories")
	@JsonView(value = { Views.Base.class })
	private double activeKilocalories;

	@Column(name = "steps")
	@JsonView(value = { Views.Base.class })
	private int steps;

	@Column(name = "distance_in_meters")
	@JsonView(value = { Views.Base.class })
	private double distanceInMeters;

	@Column(name = "workout_duration_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long workoutDurationInSeconds;

	@Column(name = "avg_heart_rate_in_bpm")
	@JsonView(value = { Views.Base.class })
	@Builder.Default
	private double avgBpm = 0.0;

	@Column(name = "resting_heart_rate_in_bpm")
	@JsonView(value = { Views.Base.class })
	@Builder.Default
	private double restingHearRate = 0.0;

	@Column(name = "active_time_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long activeTimeInSeconds;

}
