package hn.gob.sesal.model;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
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
@Table(name = "application_menus", schema = "security")
public class ApplicationMenu {

    @EmbeddedId
    private ApplicationMenuId id;

    @MapsId("applicationCode")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_code", referencedColumnName = "code", nullable = false)
    private Application application;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
        @JoinColumn(name = "parent_id", referencedColumnName = "id", insertable = false, updatable = false),
        @JoinColumn(name = "parent_application_code", referencedColumnName = "application_code", insertable = false, updatable = false)
    })
    private ApplicationMenu parent;

    @Column(name = "path", length = 255, nullable = true)
    private String path;

    @Column(name = "title", length = 150, nullable = true)
    private String title;

    @Column(name = "icon", length = 100, nullable = true)
    private String icon;

    @Column(name = "css_class", length = 100, nullable = true)
    private String cssClass;

    @Column(name = "extra_link", nullable = true)
    private Integer extraLink;

    @Column(name = "label", length = 100, nullable = true)
    private String label;

    @Column(name = "label_class", length = 100, nullable = true)
    private String labelClass;

    @Column(name = "parent_id", nullable = true)
    private Integer parentId;

    @Column(name = "parent_application_code", length = 10, nullable = false)
    private String parentApplicationCode;

    @Builder.Default
    @Column(name = "active", nullable = true)
    private Boolean active = true;

    @Column(name = "created_by", length = 100, nullable = true)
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
