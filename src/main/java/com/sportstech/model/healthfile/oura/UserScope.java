package com.sportstech.model.healthfile.oura;

import com.sportstech.model.common.AuditEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user's subscription to a specific Oura scope.
 * Links OuraDevice to Scope and contains all related ApiSubscriptions.
 */
@Entity
@Table(name = "oura_user_scope")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserScope{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "oura_device_id", nullable = false, updatable = false)
    private OuraDevice ouraDevice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scope_id", nullable = false, updatable = false)
    private Scope scope;

    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private boolean active = true;
}
