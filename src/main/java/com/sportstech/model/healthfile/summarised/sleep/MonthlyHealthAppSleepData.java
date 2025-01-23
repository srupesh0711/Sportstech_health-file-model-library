package com.sportstech.model.healthfile.summarised.sleep;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.serializer.LocalDateTimeDeserializer;
import com.sportstech.config.serializer.LocalDateTimeSerializer;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.healthfile.summarised.MonthlyHealthAppData;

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
@Table(name = "monthly_health_app_sleep_data")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class MonthlyHealthAppSleepData extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "monthly_health_app_data_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@ManyToOne
	private MonthlyHealthAppData monthlyHealthAppData;

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	@Column(name = "start_time")
	private LocalDateTime startTime;

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	@Column(name = "end_time")
	private LocalDateTime endTime;

	@Column(name = "received_data_count")
	private int incomingSleepDataCount;

	@Column(name = "total_start_time_in_min")
	private int totalStartTimeInMinutes;

	@Column(name = "total_end_time_in_min")
	private int totalEndTimeInMinutes;

	@Column(name = "average_start_time_in_min")
	private double avgStartTimeInMinutes;

	@Column(name = "average_end_time_in_min")
	private double avgEndTimeInMinutes;

}
