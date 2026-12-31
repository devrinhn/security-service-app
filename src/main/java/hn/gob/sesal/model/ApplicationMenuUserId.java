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
public class ApplicationMenuUserId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "user_name", length = 100, nullable = false)
    private String userName;

    @Column(name = "menu_id", nullable = false)
    private Integer menuId;

    @Column(name = "application_code", length = 10, nullable = false)
    private String applicationCode;
}
