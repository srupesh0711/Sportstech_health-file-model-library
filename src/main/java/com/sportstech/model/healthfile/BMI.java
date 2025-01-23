package com.sportstech.model.healthfile;

import java.util.Date;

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
@Table(name = "bmi")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class BMI extends AuditEntity {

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

	@Column(name = "gender")
	@JsonView(value = { Views.Base.class })
	private String gender;

	@Column(name = "age")
	@JsonView(value = { Views.Base.class })
	private Long age;

	@Column(name = "weight")
	@JsonView(value = { Views.Base.class })
	private Double weight;

	@Column(name = "height")
	@JsonView(value = { Views.Base.class })
	private Double height;

	@Column(name = "bmi")
	@JsonView(value = { Views.Base.class })
	private Double bmi;

	@Column(name = "height_unit")
	@JsonView(value = { Views.Base.class })
	private String heightUnit;

	@Column(name = "weight_unit")
	@JsonView(value = { Views.Base.class })
	private String weightUnit;

}
