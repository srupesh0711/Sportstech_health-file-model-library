package com.sportstech.model.healthfile;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.library.healthfile.HealthMetricsEnum;
import com.sportstech.model.library.healthfile.HealthMetricsEnumImage;
import com.sportstech.model.user.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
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
@Table(name = "user_health_metrics")
public class UserHealthMetrics extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@OneToOne
	private User user;

	@Builder.Default
	private boolean active = true;

	@JoinColumn(name = "health_metrics_enum_id", referencedColumnName = "id")
	@ManyToOne
	@JsonView(value = { Views.AppSummarized.class })
	private HealthMetricsEnum healthMetrics;

	@Transient
	@JsonView(value = { Views.Base.class })
	private String metricValue;

	@Transient
	@JsonView(value = { Views.Base.class })
	private String displayName;

	@Transient
	@JsonView(value = { Views.Base.class })
	private Map<String, HealthMetricsEnumImage> displayIcons;

	@Transient
	@JsonView(value = { Views.Base.class })
	private String displayUnit;

	@Transient
	@JsonView(value = { Views.Base.class })
	private Object value;

}
