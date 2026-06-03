package com.zmsi.persistence.dao.impl;

import com.zmsi.persistence.dao.ProductDao;
import com.zmsi.persistence.entity.ProductEntity;
import org.springframework.stereotype.Repository;

@Repository
public class ProductDaoImpl extends AbstractDao<ProductEntity, Long> implements ProductDao {
}
