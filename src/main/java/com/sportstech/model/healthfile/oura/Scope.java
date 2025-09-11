package com.sportstech.model.healthfile.oura;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a scope in the Oura API that a user can grant access to.
 * Each scope may have zero or more associated data types.
 */
@Entity
@Table(name = "oura_scope")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Scope {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", unique = true, nullable = false, length = 50)
    private ScopeType type;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "scope", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<UserScope> userScopes = new ArrayList<>();

    @OneToMany(mappedBy = "scope", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ScopeApi> scopeApis = new ArrayList<>();

    /**
     * Enum representing the fixed set of scopes supported by the Oura API.
     */
    public enum ScopeType {
        EMAIL("email"),
        PERSONAL("personal"),
        DAILY("daily"),
        HEARTRATE("heartrate"),
        WORKOUT("workout"),
        TAG("tag"),
        SESSION("session"),
        SPO2("spo2"),
        RING_CONFIGURATION("ring_configuration"),
        STRESS("stress"),
        HEART_HEALTH("heart_health");

        private final String value;

        ScopeType(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return this.value;
        }
    }

    // Bidirectional relationship management kept for consistency
    public void addUserScope(UserScope userScope) {
        userScopes.add(userScope);
        userScope.setScope(this);
    }

    public void removeUserScope(UserScope userScope) {
        userScopes.remove(userScope);
        userScope.setScope(null);
    }
}
