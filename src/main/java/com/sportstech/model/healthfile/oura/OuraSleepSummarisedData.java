package com.sportstech.model.healthfile.oura;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.sportstech.model.common.AuditEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "oura_sleep_summarised_data")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
public class OuraSleepSummarisedData extends AuditEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@JoinColumn(name = "user_id", nullable = false)
	private Long userId;

	@Column(name = "source")
	private String source;

	@Column(name = "source_type")
	private String sourceType;

	@Column(name = "local_time")
	private boolean localTime;

	@Column(name = "bed_start_time")
	private LocalDateTime bedStartTime;

	@Column(name = "bed_end_time")
	private LocalDateTime bedEndTime;

	@Column(name = "sleep_duration_in_sec")
	private Long sleepDurationInSec;

	@Builder.Default
	@Column(name = "average_hrv")
	private Double averageHrv = 0d;

	@Column(name = "resting_heart_rate")
	private Double restingHeartRate;

	@Column(name = "sleep_day")
	private LocalDate sleepDay;

}
