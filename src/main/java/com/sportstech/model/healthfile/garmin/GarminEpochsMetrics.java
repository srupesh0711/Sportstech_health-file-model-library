package com.sportstech.model.healthfile.garmin;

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
@Table(name = "garmin_epochs_metrics")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class GarminEpochsMetrics extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long Id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@ManyToOne
	private User user;

	@Column(name = "garmin_user_id")
	@JsonView(value = { Views.Base.class })
	private String userId;

	@Column(name = "user_access_token")
	@JsonView(value = { Views.Base.class })
	private String userAccessToken;

	@Column(name = "summary_id")
	@JsonView(value = { Views.Base.class })
	private String summaryId;

	@Column(name = "activity_type")
	@JsonView(value = { Views.Base.class })
	private String activityType;

	@Column(name = "active_kilo_calories")
	@JsonView(value = { Views.Base.class })
	private int activeKilocalories;

	@Column(name = "steps")
	@JsonView(value = { Views.Base.class })
	private int steps;

	@Column(name = "distance_in_meters")
	@JsonView(value = { Views.Base.class })
	private double distanceInMeters;

	@Column(name = "duration_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long durationInSeconds;

	@Column(name = "active_time_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long activeTimeInSeconds;

	@Column(name = "start_time_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long startTimeInSeconds;

	@Column(name = "start_time_offset_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long startTimeOffsetInSeconds;

	@Column(name = "met")
	@JsonView(value = { Views.Base.class })
	private double met;

	@Column(name = "intensity")
	@JsonView(value = { Views.Base.class })
	private String intensity;

	@Column(name = "mean_motion_intensity")
	@JsonView(value = { Views.Base.class })
	private double meanMotionIntensity;

	@Column(name = "max_motion_intensity")
	@JsonView(value = { Views.Base.class })
	private double maxMotionIntensity;

}
