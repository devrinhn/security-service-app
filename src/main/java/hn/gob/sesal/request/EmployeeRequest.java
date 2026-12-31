package hn.gob.sesal.request;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record EmployeeRequest(
        @NotBlank @Pattern(regexp = "[0-9]{13}") String dni,
        @NotBlank @Size(max = 100) String name,
        @Size(max = 150) @Email String personal_email,
        @Size(max = 20) String mobile_phone,
        @NotNull Integer department_office_id,
        @NotNull Integer position_id,
        @NotNull Integer funding_source_id,
        @NotBlank @Size(max = 2) String department_id,
        @NotBlank @Size(max = 2) String municipality_id,
        @NotBlank @Size(max = 100) String user_id) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
