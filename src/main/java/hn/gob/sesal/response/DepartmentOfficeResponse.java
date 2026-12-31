package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

public record DepartmentOfficeResponse(
        Integer id,
        Integer unit_id,
        String name,
        String initials,
        String description,
        Boolean active,
        String created_by,
        Instant created_at,
        String updated_by,
        Instant updated_at) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
