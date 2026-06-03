package com.zmsi.service;

import com.zmsi.dto.QueryTO;
import com.zmsi.persistence.entity.QueryEntity;

public interface QueryService {
    QueryEntity addQuery(QueryTO queryTO);
}
