package hn.gob.sesal.service;

import hn.gob.sesal.model.FundingSource;
import hn.gob.sesal.service.common.IServiceCrud;

public interface IFundingSourceService extends IServiceCrud<FundingSource, Integer> {

    boolean existsById(Integer id);
}
