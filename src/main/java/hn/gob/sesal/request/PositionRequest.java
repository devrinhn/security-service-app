package hn.gob.sesal.request;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PositionRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 200) String description,
        @NotBlank @Size(max = 100) String user_id) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
