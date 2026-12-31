package hn.gob.sesal.response;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public record ApplicationNavigationResponse(ApplicationResponse application, List<Menu> menus)
        implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    public record Menu(
            Integer id,
            String title,
            String icon,
            String path,
            String css_class,
            Integer extra_link,
            String label,
            String label_class,
            List<Menu> submenus) implements Serializable {

        @Serial
        private static final long serialVersionUID = 1L;
    }
}
