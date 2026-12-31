package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

public record UserResponse(
        String user_name,
        Integer employee_id,
        String email,
        String phone,
        Boolean use_active_directory,
        Boolean force_password_change,
        Instant password_changed_at,
        Boolean active,
        String created_by,
        Instant created_at,
        String updated_by,
        Instant updated_at) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
