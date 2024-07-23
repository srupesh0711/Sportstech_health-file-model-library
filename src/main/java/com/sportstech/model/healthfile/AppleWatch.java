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

@Entity
@Table(name = "apple_watch")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AppleWatch extends AuditEntity {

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
	@Column(name = "status")
	@JsonView(value = { Views.Base.class })
	private String status = "ACTIVE";

	@Column(name = "connection_time", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@JsonView(value = { Views.Base.class })
	private Instant connectionTime;

	@Column(name = "disconnection_time")
	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@JsonView(value = { Views.Base.class })
	private Instant disconnectionTime;

	@Column(name = "last_synced_time")
	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@JsonView(value = { Views.Base.class })
	private Instant lastSyncedTime;

	@Column(name = "connected_platform")
	@JsonView(value = { Views.AppSummarized.class, Views.CmsSummarized.class })
	private String connectedPlatform;

}
