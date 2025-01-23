package com.sportstech.model.healthfile;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.serializer.InstantMillisecondDeserializer;
import com.sportstech.config.serializer.InstantMillisecondSerializer;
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
@Table(name = "apple_watch_daily_metrics")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AppleWatchDailyMetrics extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@ManyToOne
	private User user;

	@Column(name = "log_id")
	private String logId;

	@Column(name = "activity_name")
	private String activityName;

	@Column(name = "source")
	private String source;

	@Builder.Default
	@Column(name = "calories")
	private Double calories = 0d;

	@Builder.Default
	@Column(name = "distance")
	private Double distance = 0d;

	@Column(name = "distance_unit")
	private String distanceUnit;

	@Builder.Default
	@Column(name = "duration")
	private Long duration = 0l;

	@Column(name = "pace")
	private Double pace;

	@Column(name = "speed")
	private Double speed;

	@Column(name = "steps")
	private Long steps;

	@Builder.Default
	@Column(name = "bpm")
	private Double bpm = 0d;

	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@Column(name = "start_time")
	private Instant startTime;

	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@Column(name = "end_time")
	private Instant endTime;

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL, CascadeType.DETACH })
	@JoinColumn(name = "apple_watch_daily_metrics_id")
	@JsonView(value = { Views.Base.class })
	private List<AppleSleepRecord> sleepRecords = new ArrayList<>();

}
