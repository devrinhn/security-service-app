package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/** T es la representación plana de un elemento de consulta. */
public record PageResponse<T>(
        List<T> content,
        Integer page,
        Integer size,
        Long total_elements,
        Integer total_pages) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
