package hn.gob.sesal.model;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.domain.Persistable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Entity
@DynamicUpdate
@Table(name = "users", schema = "security", uniqueConstraints = {
    @UniqueConstraint(name = "uq_users_employee_id", columnNames = {"employee_id"})
})
public class User implements Persistable<String> {

    @Id
    @Column(name = "user_name", length = 100, nullable = false)
    private String userName;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", referencedColumnName = "id", nullable = false)
    private Employee employee;

    @Column(name = "email", length = 150, nullable = true)
    private String email;

    @Column(name = "phone", length = 20, nullable = true)
    private String phone;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    @Column(name = "password", length = 255, nullable = true)
    private String password;

    @Column(name = "use_active_directory", nullable = false)
    private Boolean useActiveDirectory;

    @Column(name = "force_password_change", nullable = false)
    private Boolean forcePasswordChange;

    @Column(name = "password_changed_at", nullable = true)
    private Instant passwordChangedAt;

    @Builder.Default
    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @Column(name = "created_by", length = 100, nullable = false)
    private String createdBy;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_by", length = 100, nullable = true)
    private String updatedBy;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = true)
    private Instant updatedAt;

    @Override
    @JsonIgnore
    public String getId() {
        return userName;
    }

    @Override
    @JsonIgnore
    public boolean isNew() {
        return createdAt == null;
    }

    public static class UserBuilder {

        @Override
        public String toString() {
            return "UserBuilder";
        }
    }
}
