package com.sportstech.model.healthfile.summarised;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.serializer.LocalDateTimeDeserializer;
import com.sportstech.config.serializer.LocalDateTimeSerializer;
import com.sportstech.model.user.User;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@MappedSuperclass
public class MetricsBase {

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.Base.class })
	@OneToOne
	private User user;

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	@Column(name = "local_date_time")
	private LocalDateTime localDateTime;

	@Builder.Default
	@Column(name = "duration")
	private Long duration = 0l;

	@Builder.Default
	@Column(name = "steps")
	private Long steps = 0l;

	@Builder.Default
	@Column(name = "calories")
	private Double calories = 0.0d;

	@Builder.Default
	@Column(name = "distance")
	private Double distance = 0.0d;

	@Builder.Default
	@Column(name = "heart_rate")
	private Double heartRate = 0.0d;

	@Builder.Default
	@Column(name = "heart_rate_variability")
	private Double heartRateVariability = 0.0d;

	@Builder.Default
	@Column(name = "resting_heart_rate")
	private Double restingHeartRate = 0.0d;

	@Builder.Default
	@Column(name = "sleep")
	private Double sleep = 0.0d;

	@Builder.Default
	@Column(name = "bmi")
	private Double BMI = 0.0d;

	@Builder.Default
	@Column(name = "weight")
	private Double weight = 0.0d;

	@Builder.Default
	@Column(name = "heart_rate_count")
	private Long hearRateCount = 0l;

	@Builder.Default
	@Column(name = "heart_rate_variability_count")
	private Long heartRateVariabilityCount = 0l;

	@Builder.Default
	@Column(name = "resting_heart_rate_count")
	private Long restingHeartRateCount = 0l;

	@Builder.Default
	@Column(name = "heart_rate_compensation")
	private Double heartRateCompensation = 0.0d;

	@Builder.Default
	@Column(name = "heart_rate_variability_compensation")
	private Double heartRateVariabilityCompensation = 0.0d;

	@Builder.Default
	@Column(name = "resting_heart_rate_compensation")
	private Double restingHeartRateCompensation = 0.0d;

}
