package com.zmsi.persistence.dao.impl;

import com.zmsi.persistence.dao.QueryDao;
import com.zmsi.persistence.entity.QueryEntity;
import org.springframework.stereotype.Repository;

@Repository
public class QueryDaoImpl extends AbstractDao<QueryEntity, Long> implements QueryDao {
}
