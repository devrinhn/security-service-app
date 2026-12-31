package hn.gob.sesal.repo;

import java.util.List;

import hn.gob.sesal.model.FundingSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IFundingSourceRepository extends JpaRepository<FundingSource, Integer> {

    List<FundingSource> findByActive(boolean active);

    Page<FundingSource> findByActive(boolean active, Pageable pageable);
}
