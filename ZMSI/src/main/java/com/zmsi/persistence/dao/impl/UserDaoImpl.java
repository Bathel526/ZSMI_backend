package com.zmsi.persistence.dao.impl;

import com.zmsi.persistence.dao.UserDao;
import com.zmsi.persistence.entity.UserEntity;
import org.springframework.stereotype.Repository;

@Repository
public class UserDaoImpl extends AbstractDao<UserEntity, Long> implements UserDao {
}
