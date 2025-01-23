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
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@MappedSuperclass
public class MinutelyBase {

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.Base.class })
	@OneToOne
	private User user;

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	@Column(name = "local_date_time")
	private LocalDateTime localDateTime;

	@Column(name = "duration")
	private Long duration;

	@Column(name = "steps")
	private Long steps;

	@Column(name = "calories")
	private Long calories;

	@Column(name = "distance")
	private Double distance;

	@Column(name = "heart_rate")
	private Long heartRate;

	@Column(name = "heart_rate_variability")
	private Long heartRateVariability;

	@Column(name = "resting_heart_rate")
	private Long restingHeartRate;

	@Column(name = "sleep")
	private Double sleep;

	@Column(name = "bmi")
	private Double BMI;

	@Column(name = "weight")
	private Double weight;

}
