package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;

/** T conserva el tipo del identificador de la operación. */
public record SuccessResponse<T>(T id, Integer code, String message) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
