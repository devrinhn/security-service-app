package hn.gob.sesal.model;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "active_directory_config", schema = "security", uniqueConstraints = {
    @UniqueConstraint(name = "uq_active_directory_config_id_domain", columnNames = {"id", "domain"})
})
public class ActiveDirectoryConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "domain", length = 150, nullable = false)
    private String domain;

    @Column(name = "host", length = 255, nullable = false)
    private String host;

    @Column(name = "port", nullable = false)
    private Integer port;

    @Column(name = "base_dn", length = 500, nullable = false)
    private String baseDn;

    @Column(name = "bind_dn", length = 500, nullable = true)
    private String bindDn;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @Column(name = "bind_password_secret", length = 255, nullable = true)
    private String bindPasswordSecret;

    @Column(name = "user_search_base", length = 500, nullable = true)
    private String userSearchBase;

    @Column(name = "user_search_filter", length = 500, nullable = false)
    private String userSearchFilter;

    @Column(name = "use_ssl", nullable = false)
    private Boolean useSsl;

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

    public static class ActiveDirectoryConfigBuilder {

        @Override
        public String toString() {
            return "ActiveDirectoryConfigBuilder";
        }
    }
}
