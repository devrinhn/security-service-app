package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;

public record UserCreationResponse(
        String id,
        int code,
        String message,
        String temporary_password) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Override
    public String toString() {
        return "UserCreationResponse[id=" + id + ", code=" + code + ", message=" + message + "]";
    }
}
