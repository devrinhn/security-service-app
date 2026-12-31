package hn.gob.sesal.request;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.groups.Default;

public record ApplicationRequest(
        @NotBlank(groups = ApplicationRequest.Create.class)
        @Size(max = 10, groups = ApplicationRequest.Create.class) String code,
        @NotNull Integer application_number,
        @NotBlank @Size(max = 150) String name,
        @Size(max = 200) String description,
        @NotBlank @Size(max = 4) String initials,
        @NotBlank @Size(max = 100) String user_id,
        Boolean active) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    public interface Create extends Default {
    }
}
