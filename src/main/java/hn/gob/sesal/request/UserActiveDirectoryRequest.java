package hn.gob.sesal.request;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserActiveDirectoryRequest(
        @NotBlank @Size(max = 100) String user_name,
        @NotNull Integer active_directory_config_id,
        @NotBlank @Size(max = 150) String domain,
        @NotNull UUID object_guid,
        @NotBlank @Size(max = 100) String sam_account_name,
        @NotBlank @Size(max = 255) String user_principal_name,
        @NotBlank @Size(max = 500) String distinguished_name,
        @NotBlank @Size(max = 100) String user_id) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
}
