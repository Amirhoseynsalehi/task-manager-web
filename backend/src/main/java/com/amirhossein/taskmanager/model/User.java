package com.amirhossein.taskmanager.model;

import jakarta.persistence.*;
import java.util.UUID;
import java.time.Instant;

@Entity
@Table(
        name = "app_users",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_app_users_email",
                columnNames = "email"
        )
)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 254)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "preferred_language", nullable = false, columnDefinition = "varchar(5) not null default 'en'")
    private String preferredLanguage = "en";

    @Column(name = "time_zone", nullable = false, length = 64, columnDefinition = "varchar(64) not null default 'UTC'")
    private String timeZone = "UTC";

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected User() {
    }

    public User(String email, String passwordHash) {
        this.email = email;
        this.passwordHash = passwordHash;
    }

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getPreferredLanguage() {
        return preferredLanguage;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public void updatePreferences(String preferredLanguage, String timeZone) {
        this.preferredLanguage = preferredLanguage;
        this.timeZone = timeZone;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
