package com.zmsi.persistence.dao.impl;

import com.zmsi.persistence.dao.AddressDao;
import com.zmsi.persistence.entity.AddressEntity;
import org.springframework.stereotype.Repository;

@Repository
public class AddressDaoImpl extends AbstractDao<AddressEntity, Long> implements AddressDao {
}
