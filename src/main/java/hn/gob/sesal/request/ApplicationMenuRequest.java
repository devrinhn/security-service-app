package hn.gob.sesal.request;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.groups.Default;

public record ApplicationMenuRequest(
        @NotNull(groups = ApplicationMenuRequest.Create.class) Integer id,
        @NotBlank(groups = ApplicationMenuRequest.Create.class)
        @Size(max = 10, groups = ApplicationMenuRequest.Create.class) String application_code,
        @Size(max = 255) String path,
        @Size(max = 150) String title,
        @Size(max = 100) String icon,
        @Size(max = 100) String css_class,
        Integer extra_link,
        @Size(max = 100) String label,
        @Size(max = 100) String label_class,
        Integer parent_id,
        @NotBlank @Size(max = 10) String parent_application_code,
        @NotBlank @Size(max = 100) String user_id,
        Boolean active) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    public interface Create extends Default {
    }
}
