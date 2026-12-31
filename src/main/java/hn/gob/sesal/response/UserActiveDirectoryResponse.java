package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

public record UserActiveDirectoryResponse(
        String user_name,
        Integer active_directory_config_id,
        String domain,
        UUID object_guid,
        String sam_account_name,
        String user_principal_name,
        String distinguished_name,
        Boolean active,
        String created_by,
        Instant created_at,
        String updated_by,
        Instant updated_at) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
