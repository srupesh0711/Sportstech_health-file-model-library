package com.sportstech.model.healthfile.fitbit;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.common.AuditEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "fitbit_activities_intraday_calories")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class FitbitActivitiesIntradayCaloriesData extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@Column(name = "fitbit_daily_metrics_id")
	@JsonView(value = { Views.Base.class })
	private Long fitbitIntradayDataId;

	@Column(name = "level")
	@JsonView(value = { Views.Base.class })
	private int level;

	@Column(name = "mets")
	@JsonView(value = { Views.Base.class })
	private int mets;

	@Column(name = "time")
	@JsonView(value = { Views.Base.class })
	private String time;

	@Column(name = "value")
	@JsonView(value = { Views.Base.class })
	private Double value;

}
