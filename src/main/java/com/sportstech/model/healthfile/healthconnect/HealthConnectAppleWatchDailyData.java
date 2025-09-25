package com.sportstech.model.healthfile.healthconnect;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.serializer.LocalDateTimeDeserializer;
import com.sportstech.config.serializer.LocalDateTimeSerializer;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.user.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "health_connect_apple_watch_daily_data")
public class HealthConnectAppleWatchDailyData extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@OneToOne
	private User user;

	@Column(name = "date")
	private LocalDate date;

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	@Column(name = "local_date_time")
	private LocalDateTime localDateTime;

	@Column(name = "source")
	@JsonView(value = { Views.Base.class })
	private String source;

	@Column(name = "source_type")
	@JsonView(value = { Views.Base.class })
	private String sourceType;

	@Column(name = "activity_name")
	@JsonView(value = { Views.Base.class })
	private String activityName;

	@Column(name = "heart_rate_variability")
	@Builder.Default
	private Double heartRateVariability = 0d;

	@Column(name = "heart_rate")
	@Builder.Default
	private Double heartRate = 0d;

	@Column(name = "resting_heart_rate")
	@Builder.Default
	private Double restingHeartRate = 0d;

	@Column(name = "steps")
	@Builder.Default
	private Long steps = 0l;

	@Column(name = "distance")
	@Builder.Default
	private Double distance = 0d;

	@Column(name = "calories")
	@Builder.Default
	private Double calories = 0d;

	@Column(name = "start_interval")
	private String startInterval;

	@Column(name = "end_interval")
	private String endInterval;

}
