package hn.gob.sesal.model;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class MunicipalityId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "municipality_id", length = 2, nullable = false)
    private String municipalityId;

    @Column(name = "department_id", length = 2, nullable = false)
    private String departmentId;
}
