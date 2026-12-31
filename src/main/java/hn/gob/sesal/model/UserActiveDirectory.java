package hn.gob.sesal.model;

import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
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
@Table(name = "users_active_directory", schema = "security", uniqueConstraints = {
    @UniqueConstraint(name = "uq_users_active_directory_object_guid", columnNames = {"object_guid"}),
    @UniqueConstraint(name = "uq_users_active_directory_domain_sam_account_name", columnNames = {"domain", "sam_account_name"})
})
public class UserActiveDirectory {

    @Id
    @Column(name = "user_name", length = 100, nullable = false)
    private String userName;

    @MapsId
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_name", referencedColumnName = "user_name", nullable = false)
    private User user;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
        @JoinColumn(name = "active_directory_config_id", referencedColumnName = "id", nullable = false),
        @JoinColumn(name = "domain", referencedColumnName = "domain", nullable = false)
    })
    private ActiveDirectoryConfig activeDirectoryConfig;

    @Column(name = "object_guid", nullable = false)
    private UUID objectGuid;

    @Column(name = "sam_account_name", length = 100, nullable = false)
    private String samAccountName;

    @Column(name = "user_principal_name", length = 255, nullable = false)
    private String userPrincipalName;

    @Column(name = "distinguished_name", length = 500, nullable = false)
    private String distinguishedName;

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
