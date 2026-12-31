package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

public record EmployeeResponse(
        Integer id,
        String dni,
        String name,
        String personal_email,
        String mobile_phone,
        Integer department_office_id,
        Integer position_id,
        Integer funding_source_id,
        String department_id,
        String municipality_id,
        Boolean active,
        String created_by,
        Instant created_at,
        String updated_by,
        Instant updated_at) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
