package hn.gob.sesal.request;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.groups.Default;

public record UserRequest(
        @NotBlank(groups = UserRequest.Create.class)
        @Size(max = 100, groups = UserRequest.Create.class) String user_name,
        @NotNull Integer employee_id,
        @Size(max = 150) @Email String email,
        @Size(max = 20) String phone,
        @NotNull Boolean use_active_directory,
        @NotBlank @Size(max = 100) String user_id,
        Boolean active) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    public interface Create extends Default {
    }
}
