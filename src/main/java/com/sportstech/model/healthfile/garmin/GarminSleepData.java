package com.sportstech.model.healthfile.garmin;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.attributeconverter.ListJsonConverter;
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
@Table(name = "garmin_sleep_data")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class GarminSleepData extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long Id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@ManyToOne
	private User user;

	@Column(name = "garmin_daily_metrics_id")
	@JsonView(value = { Views.Base.class })
	private Long garminDailyMetricId;

	@Column(name = "garmin_user_id")
	@JsonView(value = { Views.Base.class })
	private String userId;

	@Column(name = "summary_id")
	@JsonView(value = { Views.Base.class })
	private String summaryId;

	@Column(name = "calendar_date")
	@JsonView(value = { Views.Base.class })
	private Date calendarDate;

	@Column(name = "duration_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long durationInSeconds;

	@Column(name = "total_nap_duration_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long totalNapDurationInSeconds;

	@Column(name = "start_time_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long startTimeInSeconds;

	@Column(name = "start_time_offset_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long startTimeOffsetInSeconds;

	@Column(name = "unmeasurable_sleep_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long unmeasurableSleepInSeconds;

	@Column(name = "deep_sleep_duration_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long deepSleepDurationInSeconds;

	@Column(name = "light_sleep_duration_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long lightSleepDurationInSeconds;

	@Column(name = "rem_sleep_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long remSleepInSeconds;

	@Column(name = "awake_duration_in_seconds")
	@JsonView(value = { Views.Base.class })
	private long awakeDurationInSeconds;

	@Column(name = "sleep_levels_map")
	@JsonView(value = { Views.Base.class })
	private String sleepLevelsMap;

	@Column(name = "validation")
	@JsonView(value = { Views.Base.class })
	private String validation;

	@Column(name = "time_offset_sleep_spo2")
	private String timeOffsetSleepSpo2;

	@Column(name = "time_offset_sleep_respiration")
	private String timeOffsetSleepRespiration;

	@Column(name = "overall_sleep_score")
	@Convert(converter = MapJsonConverter.class)
	private Map<String, Object> overallSleepScore;

	@Column(name = "sleep_scores")
	@Convert(converter = MapJsonConverter.class)
	private Map<String, Object> sleepScores;

	@Column(name = "naps")
	@Convert(converter = ListJsonConverter.class)
	private List<Object> naps;

}
