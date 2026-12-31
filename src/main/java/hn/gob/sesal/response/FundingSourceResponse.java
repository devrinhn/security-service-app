package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

public record FundingSourceResponse(
        Integer id,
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
