package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.ApplicationMenuUser;
import hn.gob.sesal.model.ApplicationMenuUserId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IApplicationMenuUserRepository extends JpaRepository<ApplicationMenuUser, ApplicationMenuUserId> {

    @Query("""
            select assignment
            from ApplicationMenuUser assignment
            join assignment.user account
            join fetch assignment.applicationMenu menu
            join fetch menu.application app
            where account.userName = :userName and app.code = :applicationCode
              and account.active = true and app.active = true
              and menu.active = true and assignment.active = true
            order by menu.id.id
            """)
    List<ApplicationMenuUser> findAuthorized(@Param("userName") String userName,
                                             @Param("applicationCode") String applicationCode);

    List<ApplicationMenuUser> findByActive(boolean active);

    Page<ApplicationMenuUser> findByActive(boolean active, Pageable pageable);
}
