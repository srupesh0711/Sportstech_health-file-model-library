package com.sportstech.model.healthfile;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.serializer.InstantMillisecondDeserializer;
import com.sportstech.config.serializer.InstantMillisecondSerializer;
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
@Table(name = "health_file_data")
public class HealthFileData extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@OneToOne
	private User user;

	@Column(name = "source")
	@JsonView(value = { Views.Base.class })
	private String source;

	@Column(name = "source_type")
	@JsonView(value = { Views.Base.class })
	private String sourceType;

	@Column(name = "activity_name")
	@JsonView(value = { Views.Base.class })
	private String activityName;

	@Column(name = "activity_id")
	@JsonView(value = { Views.Base.class })
	private String activityId;

	@Column(name = "start_time")
	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@JsonView(value = { Views.Base.class })
	private Instant startTime;

	@Column(name = "end_time")
	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@JsonView(value = { Views.Base.class })
	private Instant endTime;

	@Column(name = "calories")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Double calories = 0d;

	@Column(name = "speed")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Double speed = 0d;

	@Column(name = "distance")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Double distance = 0d;

	@Column(name = "duration")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Long duration = 0l;

	@Column(name = "steps")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Long steps = 0l;

	@Column(name = "pace")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Double pace = 0d;

	@Column(name = "avg_bpm")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Double avgBpm = 0d;

	@Column(name = "power_consumption")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Double powerConsumption = 0d;

	@Column(name = "resistance")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Double resistance = 0d;

	@Column(name = "frequency")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Double frequency = 0d;

	@Column(name = "incline")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Double incline = 0d;

	@Column(name = "rpm")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Double rpm = 0d;

	@Column(name = "spm")
	@JsonView(value = { Views.AppSummarized.class })
	@Builder.Default
	private Double spm = 0d;

	@Column(name = "client")
	@JsonView(value = { Views.Base.class })
	private String client;

	@Column(name = "category_name")
	@JsonView(value = { Views.Base.class })
	private String categoryName;

	@Column(name = "category_constant")
	@JsonView(value = { Views.Base.class })
	private String categoryConstant;

}
