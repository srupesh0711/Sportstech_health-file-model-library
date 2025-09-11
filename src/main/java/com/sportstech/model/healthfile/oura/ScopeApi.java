package com.sportstech.model.healthfile.oura;

import com.sportstech.model.common.AuditEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a mapping between a scope and its associated API data types.
 * Each scope can have multiple data types that can be subscribed to.
 */
@Entity
@Table(name = "oura_scope_api",
       uniqueConstraints = @UniqueConstraint(columnNames = {"scope_id", "data_type"}))
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScopeApi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scope_id", nullable = false, updatable = false)
    private Scope scope;

    @Column(name = "data_type", nullable = false, length = 100)
    private String dataType;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Builder.Default
    @OneToMany(mappedBy = "scopeApi", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ApiSubscription> apiSubscriptions = new ArrayList<>();

    // Helper methods for bidirectional relationship with ApiSubscription
    public void addApiSubscription(ApiSubscription subscription) {
        apiSubscriptions.add(subscription);
        subscription.setScopeApi(this);
    }

    public void removeApiSubscription(ApiSubscription subscription) {
        apiSubscriptions.remove(subscription);
        subscription.setScopeApi(null);
    }
}

