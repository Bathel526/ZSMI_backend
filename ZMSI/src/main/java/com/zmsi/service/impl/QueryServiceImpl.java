package com.zmsi.service.impl;

import com.zmsi.dto.QueryTO;
import com.zmsi.mapper.QueryMapper;
import com.zmsi.persistence.dao.QueryDao;
import com.zmsi.persistence.dao.UserDao;
import com.zmsi.persistence.entity.QueryEntity;
import com.zmsi.persistence.entity.UserEntity;
import com.zmsi.service.QueryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class QueryServiceImpl implements QueryService {

    private final QueryDao queryDao;
    private final UserDao userDao;

    @Autowired
    public QueryServiceImpl(QueryDao queryDao, UserDao userDao) {
        this.queryDao = queryDao;
        this.userDao = userDao;
    }



    @Override
    public QueryEntity addQuery(QueryTO queryTO) {
        UserEntity userEntity = userDao.findOne(queryTO.getUserId());
        if (userEntity == null) {
            return null;
        }
        QueryEntity queryEntity = QueryMapper.mapToEntity(queryTO, userEntity);
        return queryDao.save(queryEntity);
    }

}