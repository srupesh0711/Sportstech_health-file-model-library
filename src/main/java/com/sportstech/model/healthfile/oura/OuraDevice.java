package com.sportstech.model.healthfile.oura;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.serializer.InstantMillisecondDeserializer;
import com.sportstech.config.serializer.InstantMillisecondSerializer;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.user.User;
import com.sportstech.serializer.OffsetDateTimeDeserializer;
import com.sportstech.serializer.OffsetDateTimeSerializer;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Represents a user's Oura device connection with OAuth tokens and subscription
 * details.
 */
@Entity
@Table(name = "oura_device")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class OuraDevice extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
	@JsonView(value = { Views.AppDetailed.class })
	@ManyToOne(fetch = FetchType.LAZY)
	private User user;

	@Column(name = "oura_id", nullable = false, length = 100)
	@JsonView(value = { Views.Base.class })
	private String ouraUserId;

	@Column(name = "access_token", nullable = false, length = 512)
	@JsonView(value = { Views.AppSummarized.class })
	private String accessToken;

	@Column(name = "refresh_token", length = 512)
	@JsonView(value = { Views.AppSummarized.class })
	private String refreshToken;

	@Column(name = "token_type", length = 50)
	@JsonView(value = { Views.Base.class })
	private String tokenType;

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

	@Column(name = "connection_time")
	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@JsonView(value = { Views.Base.class })
	private Instant connectionTime;

	@Column(name = "disconnection_time")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
	@JsonSerialize(using = OffsetDateTimeSerializer.class)
	@JsonDeserialize(using = OffsetDateTimeDeserializer.class)
	@JsonView(value = { Views.Base.class })
	private OffsetDateTime disconnectionTime;

	@Builder.Default
	@Enumerated(EnumType.STRING)
	@Column(name = "status", length = 20, nullable = false)
	private SubscriptionStatus status = SubscriptionStatus.ACTIVE;

	@OneToMany(mappedBy = "ouraDevice", cascade = CascadeType.ALL, orphanRemoval = true)
	@Builder.Default
	private List<UserScope> userScopes = new ArrayList<>();

	@Column(name = "connected_platform")
	@JsonView(value = { Views.Base.class })
	private String connectedPlatform;

	// Helper methods for bidirectional relationship with UserScope
	public void addUserScope(UserScope userScope) {
		userScopes.add(userScope);
		userScope.setOuraDevice(this);
	}

	public void removeUserScope(UserScope userScope) {
		userScopes.remove(userScope);
		userScope.setOuraDevice(null);
	}

}
