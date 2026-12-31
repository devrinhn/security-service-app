package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

public record ActiveDirectoryConfigResponse(
        Integer id,
        String name,
        String domain,
        String host,
        Integer port,
        String base_dn,
        String bind_dn,
        String user_search_base,
        String user_search_filter,
        Boolean use_ssl,
        Boolean active,
        String created_by,
        Instant created_at,
        String updated_by,
        Instant updated_at) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
