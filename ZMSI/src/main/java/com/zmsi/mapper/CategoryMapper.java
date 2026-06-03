package com.zmsi.mapper;

import com.zmsi.dto.CategoryTO;
import com.zmsi.persistence.entity.CategoryEntity;

public final class CategoryMapper {

    public static CategoryTO mapToTO(final CategoryEntity categoryEntity) {
        if (categoryEntity == null) {
            return null;
        }
        CategoryTO categoryTO = new CategoryTO();
        categoryTO.setId(categoryEntity.getId());
        categoryTO.setCategoryName(categoryEntity.getCategoryName());

        return categoryTO;
    }

    public static String mapToCategoryName (final CategoryEntity categoryEntity) {
        return categoryEntity.getCategoryName();
    }

}
