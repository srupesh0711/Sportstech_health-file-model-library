package com.sportstech.model.healthfile;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.library.healthfile.OtherMetricsEnum;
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

@Entity
@Table(name = "weight")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Weight extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@OneToOne
	private User user;

	@JoinColumn(name = "other_metrics_enum_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@OneToOne
	private OtherMetricsEnum otherMetrics;

	@Column(name = "recorded_date")
	@JsonView(value = { Views.Base.class })
	private Date recordedDate;

	@Column(name = "weight")
	@JsonView(value = { Views.Base.class })
	private Double weight;

	@Column(name = "weight_unit")
	@JsonView(value = { Views.Base.class })
	private String weightUnit;

	@Column(name = "bodyFat")
	@JsonView(value = { Views.Base.class })
	private Long bodyFat;

}
