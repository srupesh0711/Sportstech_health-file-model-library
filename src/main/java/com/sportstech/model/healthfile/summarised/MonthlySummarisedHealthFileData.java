package com.sportstech.model.healthfile.summarised;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.healthfile.summarised.sleep.MonthlySummarisedHealthFileSleepData;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "monthly_summarised_health_file_data")
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class MonthlySummarisedHealthFileData extends MetricsBase {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@Builder.Default
	@OneToMany(mappedBy = "monthlySummarisedHealthFileData", cascade = CascadeType.MERGE)
	@JsonView(value = { Views.AppDetailed.class })
	@OrderBy("startTime ASC")
	private List<MonthlySummarisedHealthFileSleepData> sleepData = new ArrayList<>();

	@Builder.Default
	@Column(name = "avg_sleep_start_time")
	private Double avgSleepStartTime = 0.0d;

	@Builder.Default
	@Column(name = "avg_sleep_end_time")
	private Double avgSleepEndTime = 0.0d;

}
