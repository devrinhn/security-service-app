CREATE INDEX idx_units_institutions
    ON general.units (institution_id);

CREATE INDEX idx_department_offices_units
    ON general.department_offices (unit_id);

CREATE INDEX idx_municipalities_departments
    ON general.municipalities (department_id);

CREATE INDEX idx_employees_department_offices
    ON general.employees (department_office_id);

CREATE INDEX idx_employees_positions
    ON general.employees (position_id);

CREATE INDEX idx_employees_funding_sources
    ON general.employees (funding_source_id);

CREATE INDEX idx_employees_municipalities
    ON general.employees (municipality_id, department_id);

CREATE INDEX idx_users_active_directory_active_directory_config
    ON security.users_active_directory (active_directory_config_id, domain);

CREATE INDEX idx_application_menus_applications
    ON security.application_menus (application_code);

CREATE INDEX idx_application_menus_parent
    ON security.application_menus (parent_id, parent_application_code);

CREATE INDEX idx_application_menu_users_application_menus
    ON security.application_menu_users (menu_id, application_code);
