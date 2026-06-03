package com.zmsi.mapper;

import com.zmsi.dto.QueryTO;
import com.zmsi.persistence.entity.QueryEntity;
import com.zmsi.persistence.entity.UserEntity;

public final class QueryMapper {
    public static QueryEntity mapToEntity (final QueryTO queryTO, UserEntity userEntity) {
        if (queryTO == null) {
            return null;
        }
        final QueryEntity queryEntity = new QueryEntity();
        queryEntity.setQuery(queryTO.getQuery());
        return queryEntity;
    }
}
