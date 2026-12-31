package hn.gob.sesal.mapper;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import hn.gob.sesal.model.DepartmentOffice;
import hn.gob.sesal.model.Employee;
import hn.gob.sesal.model.FundingSource;
import hn.gob.sesal.model.Municipality;
import hn.gob.sesal.model.MunicipalityId;
import hn.gob.sesal.model.Position;
import hn.gob.sesal.request.EmployeeRequest;
import hn.gob.sesal.response.PageResponse;
import hn.gob.sesal.response.EmployeeResponse;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequest request, boolean create) {
        return Employee.builder()
                .dni(request.dni())
                .name(request.name())
                .personalEmail(request.personal_email())
                .mobilePhone(request.mobile_phone())
                .departmentOffice(DepartmentOffice.builder().id(request.department_office_id()).build())
                .position(Position.builder().id(request.position_id()).build())
                .fundingSource(FundingSource.builder().id(request.funding_source_id()).build())
                .municipality(Municipality.builder()
                        .id(new MunicipalityId(request.municipality_id(), request.department_id()))
                        .build())
                .createdBy(create ? request.user_id() : null)
                .updatedBy(create ? null : request.user_id())
                .build();
    }

    public EmployeeResponse toResponse(Employee entity) {
        return new EmployeeResponse(
                entity.getId(),
                entity.getDni(),
                entity.getName(),
                entity.getPersonalEmail(),
                entity.getMobilePhone(),
                entity.getDepartmentOffice().getId(),
                entity.getPosition().getId(),
                entity.getFundingSource().getId(),
                entity.getMunicipality().getId().getDepartmentId(),
                entity.getMunicipality().getId().getMunicipalityId(),
                entity.getActive(),
                entity.getCreatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedBy(),
                entity.getUpdatedAt());
    }

    public List<EmployeeResponse> toResponses(List<Employee> entities) {
        return entities.stream().map(this::toResponse).toList();
    }

    public PageResponse<EmployeeResponse> toPageResponse(Page<Employee> page) {
        return new PageResponse<>(toResponses(page.getContent()), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
