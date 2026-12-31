package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

public record ApplicationMenuResponse(
        Integer id,
        String application_code,
        String path,
        String title,
        String icon,
        String css_class,
        Integer extra_link,
        String label,
        String label_class,
        Integer parent_id,
        String parent_application_code,
        Boolean active,
        String created_by,
        Instant created_at,
        String updated_by,
        Instant updated_at) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
