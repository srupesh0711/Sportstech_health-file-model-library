package com.sportstech.model.healthfile.fitbit;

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
@Table(name = "fitbit_device")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class FitbitDevice extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "user_id", referencedColumnName = "id")
	@JsonView(value = { Views.AppDetailed.class })
	@OneToOne
	private User user;

	@Column(name = "fitbit_user_id")
	@JsonView(value = { Views.Base.class })
	private String fitbitUserId;

	@Column(name = "access_token")
	@JsonView(value = { Views.AppSummarized.class })
	private String accessToken;

	@Column(name = "refresh_token")
	@JsonView(value = { Views.AppDetailed.class })
	private String refreshToken;

	@Column(name = "token_type")
	@JsonView(value = { Views.Base.class })
	private String tokenType;

	@Column(name = "scope")
	@JsonView(value = { Views.AppSummarized.class })
	private String scope;

	@Column(name = "expires_in_seconds")
	@JsonView(value = { Views.AppSummarized.class })
	private Long expiresInSeconds;

	@Column(name = "last_token_updated_time")
	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@JsonView(value = { Views.Base.class })
	private Instant lastTokenUpdatedTime;

	@Column(name = "last_synced_time")
	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@JsonView(value = { Views.Base.class })
	private Instant lastSyncedTime;

	@Column(name = "connected_platform")
	@JsonView(value = { Views.AppSummarized.class })
	private String connectedPlatform;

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

	@Builder.Default
	@Column(name = "status")
	@JsonView(value = { Views.AppDetailed.class })
	private String status = "ACTIVE";

	@Column(name = "token_expiry_date")
	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@JsonView(value = { Views.Base.class })
	private Instant tokenExpiryDate;

}
