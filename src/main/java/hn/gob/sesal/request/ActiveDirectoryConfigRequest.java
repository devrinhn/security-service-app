package hn.gob.sesal.request;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ActiveDirectoryConfigRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Size(max = 150) String domain,
        @NotBlank @Size(max = 255) String host,
        @NotNull Integer port,
        @NotBlank @Size(max = 500) String base_dn,
        @Size(max = 500) String bind_dn,
        @Size(max = 255) String bind_password_secret,
        @Size(max = 500) String user_search_base,
        @NotBlank @Size(max = 500) String user_search_filter,
        @NotNull Boolean use_ssl,
        @NotBlank @Size(max = 100) String user_id) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Override
    public String toString() {
        return "ActiveDirectoryConfigRequest";
    }
}
