package com.sportstech.model.healthfile.fitbit;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.user.User;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "fitbit_daily_metrics")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class FitbitDailyMetrics extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@ManyToOne
	private User user;

	@Column(name = "fitbit_user_id")
	@JsonView(value = { Views.Base.class })
	private String fitbitUserId;

	@Column(name = "calendar_date")
	@JsonView(value = { Views.Base.class })
	private Date calendarDate;

	@Column(name = "activity_type")
	@JsonView(value = { Views.Base.class })
	private String activityType;

	@Column(name = "total_steps")
	@JsonView(value = { Views.Base.class })
	private String totalSteps;

	@Column(name = "total_floors")
	@JsonView(value = { Views.Base.class })
	private String totalFloors;

	@Column(name = "total_elevation")
	@JsonView(value = { Views.Base.class })
	private String totalElevation;

	@Column(name = "total_distance")
	@JsonView(value = { Views.Base.class })
	private String totalDistance;

	@Column(name = "total_calories")
	@JsonView(value = { Views.Base.class })
	private String totalCalories;

	@Column(name = "heart_rate")
	@JsonView(value = { Views.Base.class })
	private String heartRate;

	@Column(name = "custom_heart_rate_zones")
	@JsonView(value = { Views.Base.class })
	private String customHeartRateZones;

	@Column(name = "heart_rate_zones")
	@JsonView(value = { Views.Base.class })
	private String heartRateZones;

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL, CascadeType.DETACH })
	@JoinColumn(name = "fitbit_daily_metrics_id")
	@JsonView(value = { Views.Base.class })
	private List<FitbitActivitiesIntradayStepsData> stepsTimelyData = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL, CascadeType.DETACH })
	@JoinColumn(name = "fitbit_daily_metrics_id")
	@JsonView(value = { Views.Base.class })
	private List<FitbitActivitiesIntradayFloorsData> floorsTimelyData = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL, CascadeType.DETACH })
	@JoinColumn(name = "fitbit_daily_metrics_id")
	@JsonView(value = { Views.Base.class })
	private List<FitbitActivitiesIntradayElevationData> elevationTimelyData = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL, CascadeType.DETACH })
	@JoinColumn(name = "fitbit_daily_metrics_id")
	@JsonView(value = { Views.Base.class })
	private List<FitbitActivitiesIntradayDistanceData> distanceTimelyData = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL, CascadeType.DETACH })
	@JoinColumn(name = "fitbit_daily_metrics_id")
	@JsonView(value = { Views.Base.class })
	private List<FitbitActivitiesIntradayCaloriesData> caloriesTimelyData = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL, CascadeType.DETACH })
	@JoinColumn(name = "fitbit_daily_metrics_id")
	@JsonView(value = { Views.Base.class })
	private List<FitbitActivitiesIntradayHeartData> heartTimelyData = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL, CascadeType.DETACH })
	@JoinColumn(name = "fitbit_daily_metrics_id")
	@JsonView(value = { Views.Base.class })
	private List<FitbitSleepRecord> sleepRecords = new ArrayList<>();

}
