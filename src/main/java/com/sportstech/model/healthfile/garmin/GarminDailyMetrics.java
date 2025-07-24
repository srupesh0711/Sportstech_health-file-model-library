package com.sportstech.model.healthfile.garmin;

import java.util.Date;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.attributeconverter.MapJsonConverter;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.user.User;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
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
@Table(name = "garmin_daily_metrics")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class GarminDailyMetrics extends AuditEntity {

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

	@Column(name = "calendar_date")
	@JsonView(value = { Views.Base.class })
	private Date calendarDate;

	@Column(name = "activity_type")
	@JsonView(value = { Views.Base.class })
	private String activityType;

	@Column(name = "active_kilo_calories")
	@JsonView(value = { Views.Base.class })
	private int activeKilocalories;

	@Column(name = "bmr_kilo_calories")
	@JsonView(value = { Views.Base.class })
	private int bmrKilocalories;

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

	@Column(name = "moderate_intensity_duration_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long moderateIntensityDurationInSeconds;

	@Column(name = "vigorous_intensity_duration_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long vigorousIntensityDurationInSeconds;

	@Column(name = "floors_climbed")
	@JsonView(value = { Views.Base.class })
	private int floorsClimbed;

	@Column(name = "min_heart_rate_in_bpm")
	@JsonView(value = { Views.Base.class })
	private int minHeartRateInBeatsPerMinute;

	@Column(name = "max_heart_rate_in_bpm")
	@JsonView(value = { Views.Base.class })
	private int maxHeartRateInBeatsPerMinute;

	@Column(name = "avg_heart_rate_in_bpm")
	@JsonView(value = { Views.Base.class })
	private int averageHeartRateInBeatsPerMinute;

	@Column(name = "resting_heart_rate_in_bpm")
	@JsonView(value = { Views.Base.class })
	private int restingHeartRateInBeatsPerMinute;

	@Column(name = "time_offset_heart_rate_samples")
	@JsonView(value = { Views.Base.class })
	@Convert(converter = MapJsonConverter.class)
	private Map<String, Object> timeOffsetHeartRateSamples;

	@Column(name = "steps_goal")
	@JsonView(value = { Views.Base.class })
	private int stepsGoal;

	@Column(name = "intensity_duration_goal_in_sec")
	@JsonView(value = { Views.Base.class })
	private int intensityDurationGoalInSeconds;

	@Column(name = "floors_climbed_goal")
	@JsonView(value = { Views.Base.class })
	private int floorsClimbedGoal;

	@Column(name = "avg_stress_level")
	@JsonView(value = { Views.Base.class })
	private int averageStressLevel;

	@Column(name = "max_stress_level")
	@JsonView(value = { Views.Base.class })
	private int maxStressLevel;

	@Column(name = "stress_duration_in_sec")
	@JsonView(value = { Views.Base.class })
	private int stressDurationInSeconds;

	@Column(name = "rest_stress_duration_in_sec")
	@JsonView(value = { Views.Base.class })
	private int restStressDurationInSeconds;

	@Column(name = "activity_stress_duration_in_sec")
	@JsonView(value = { Views.Base.class })
	private int activityStressDurationInSeconds;

	@Column(name = "low_stress_duration_in_sec")
	@JsonView(value = { Views.Base.class })
	private int lowStressDurationInSeconds;

	@Column(name = "medium_stress_duration_in_sec")
	@JsonView(value = { Views.Base.class })
	private int mediumStressDurationInSeconds;

	@Column(name = "highest_stress_duration_in_sec")
	@JsonView(value = { Views.Base.class })
	private int highStressDurationInSeconds;

	@Column(name = "stress_qualifier")
	@JsonView(value = { Views.Base.class })
	private String stressQualifier;

	@Column(name = "received_data_count")
	@JsonView(value = { Views.Base.class })
	private int incomingDataCount;

	@Column(name = "data_received_time")
	@JsonView(value = { Views.Base.class })
	private long dataReceivedTime;

}
