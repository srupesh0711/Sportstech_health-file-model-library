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
@Table(name = "garmin_deleted_user_activity_log")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class GarminDeletedUserActivityLog extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@ManyToOne
	private User user;

	@Column(name = "garmin_user_id")
	private String userId;

	@Column(name = "user_access_token")
	private String userAccessToken;

	@Column(name = "summary_id")
	private String summaryId;

	@Column(name = "activity_id")
	private String activityId;

	@Column(name = "activity_name")
	private String activityName;

	@Column(name = "activity_description")
	private String activityDescription;

	@Column(name = "is_parent")
	private Boolean isParent;

	@Column(name = "parent_summary_id")
	private String parentSummaryId;

	@Column(name = "duration_in_seconds")
	private Long durationInSeconds;

	@Column(name = "start_time_in_seconds")
	private Long startTimeInSeconds;

	@Column(name = "start_time_offset_in_seconds")
	private Long startTimeOffsetInSeconds;

	@Column(name = "activity_type")
	private String activityType;

	@Column(name = "average_bike_cadence_in_rounds_per_minute")
	private Double averageBikeCadenceInRoundsPerMinute;

	@Column(name = "average_heart_rate_in_beats_per_minute")
	private Double averageHeartRateInBeatsPerMinute;

	@Column(name = "average_run_cadence_in_steps_per_minute")
	private Double averageRunCadenceInStepsPerMinute;

	@Column(name = "average_push_cadence_in_pushes_per_minute")
	private Double averagePushCadenceInPushesPerMinute;

	@Column(name = "average_speed_in_meters_per_second")
	private Double averageSpeedInMetersPerSecond;

	@Column(name = "average_swim_cadence_in_strokes_per_minute")
	private Double averageSwimCadenceInStrokesPerMinute;

	@Column(name = "average_pace_in_minutes_per_kilometer")
	private Double averagePaceInMinutesPerKilometer;

	@Column(name = "active_kilo_calories")
	private Double activeKilocalories;

	@Column(name = "device_name")
	private String deviceName;

	@Column(name = "distance_in_meters")
	private Double distanceInMeters;

	@Column(name = "max_bike_cadence_in_rounds_per_minute")
	private Double maxBikeCadenceInRoundsPerMinute;

	@Column(name = "max_heart_rate_in_beats_per_minute")
	private Long maxHeartRateInBeatsPerMinute;

	@Column(name = "max_pace_in_minutes_per_kilometer")
	private Double maxPaceInMinutesPerKilometer;

	@Column(name = "max_run_cadence_in_steps_per_minute")
	private Double maxRunCadenceInStepsPerMinute;

	@Column(name = "max_push_cadence_in_pushes_per_minute")
	private Double maxPushCadenceInPushesPerMinute;

	@Column(name = "max_speed_in_meters_per_second")
	private Double maxSpeedInMetersPerSecond;

	@Column(name = "number_of_active_lengths")
	private Long numberOfActiveLengths;

	@Column(name = "starting_latitude_in_degree")
	private Double startingLatitudeInDegree;

	@Column(name = "starting_longitude_in_degree")
	private Double startingLongitudeInDegree;

	@Column(name = "steps")
	private Long steps;

	@Column(name = "pushes")
	private Long pushes;

	@Column(name = "total_elevation_gain_in_meters")
	private Long totalElevationGainInMeters;

	@Column(name = "total_elevation_loss_in_meters")
	private Long totalElevationLossInMeters;

	@Column(name = "manual")
	private Boolean manual;

	@Column(name = "is_web_upload")
	private Boolean isWebUpload;

}
