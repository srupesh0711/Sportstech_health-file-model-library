package com.sportstech.model.healthfile;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.config.attributeconverter.ObjectDataJsonConverter;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.serializer.LocalDateTimeDeserializer;
import com.sportstech.config.serializer.LocalDateTimeSerializer;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.library.healthfile.GoalEnum;
import com.sportstech.model.user.User;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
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
@Table(name = "user_goals")
public class UserGoal extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@OneToOne
	private User user;

	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	@Column(name = "local_date_time")
	private LocalDateTime localDateTime;

	@JoinColumn(name = "goal_enum_id", referencedColumnName = "id")
	@JsonView(value = { Views.Base.class })
	@OneToOne
	private GoalEnum goal;

	@Column(name = "value")
	@JsonView(value = { Views.Base.class })
	@Convert(converter = ObjectDataJsonConverter.class)
	private Object targetValue;

	@Column(name = "active")
	@JsonView(value = { Views.Base.class })
	private boolean active;

}
