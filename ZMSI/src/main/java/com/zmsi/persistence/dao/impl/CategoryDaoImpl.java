package com.zmsi.persistence.dao.impl;

import com.zmsi.persistence.dao.CategoryDao;
import com.zmsi.persistence.entity.CategoryEntity;
import org.springframework.stereotype.Repository;

@Repository
public class CategoryDaoImpl extends AbstractDao <CategoryEntity, Long> implements CategoryDao {
}
