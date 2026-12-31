package hn.gob.sesal.model;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Entity
@Table(name = "applications", schema = "security", uniqueConstraints = {
    @UniqueConstraint(name = "uq_applications_application_number", columnNames = {"application_number"})
})
public class Application {

    @Id
    @Column(name = "code", length = 10, nullable = false)
    private String code;

    @Column(name = "application_number", nullable = false)
    private Integer applicationNumber;

    @Column(name = "name", length = 150, nullable = false)
    private String name;

    @Column(name = "description", length = 200, nullable = true)
    private String description;

    @Column(name = "initials", length = 4, nullable = false)
    private String initials;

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
}
