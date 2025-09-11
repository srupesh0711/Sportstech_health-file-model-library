package com.sportstech.model.healthfile.oura;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.serializer.OffsetDateTimeDeserializer;
import com.sportstech.serializer.OffsetDateTimeSerializer;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents a user's subscription to a specific data type within a scope.
 * Each subscription can have multiple event types and is associated with a unique
 * subscription ID from Oura along with an expiry date.
 */
@Entity
@Table(name = "oura_api_subscription")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiSubscription{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scope_api_id", nullable = false)
    private ScopeApi scopeApi;

    @Column(name = "subscription_id", length = 255, unique = true)
    private String subscriptionId;

    @Column(name = "expiry_date")
    private LocalDateTime expiryDate;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private SubscriptionStatus status = SubscriptionStatus.ACTIVE;

    @ElementCollection
    @CollectionTable(
        name = "subscription_event_types",
        joinColumns = @JoinColumn(name = "subscription_id")
    )
    @Column(name = "event_type")
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Set<EventTypes> eventTypes = new HashSet<>();

    /**
     * Checks if the subscription is currently active.
     *
     * @return true if the subscription is active and not expired, false otherwise
     */
    public boolean isActive() {
        return status == SubscriptionStatus.ACTIVE && 
               (expiryDate == null || expiryDate.isAfter(LocalDateTime.now()));
    }

    /**
     * Adds an event type to this subscription if not already present.
     *
     * @param eventType The event type to add
     * @return true if the event type was added, false if it was already present
     */
    public boolean addEventType(EventTypes eventType) {
        return eventTypes.add(eventType);
    }

    /**
     * Removes an event type from this subscription.
     *
     * @param eventType The event type to remove
     * @return true if the event type was removed, false if it wasn't present
     */
    public boolean removeEventType(EventTypes eventType) {
        return eventTypes.remove(eventType);
    }
}
