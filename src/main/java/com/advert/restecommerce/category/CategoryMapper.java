package com.advert.restecommerce.category;

import com.advert.restecommerce.category.dto.CategoryRequest;
import com.advert.restecommerce.category.dto.CategoryResponse;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
    public CategoryResponse toCategoryResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }

    public Category toCategory(CategoryRequest request) {
        Category category = new Category();

        category.setName(request.name());
        category.setDescription(request.description());
        return category;
    }

    public void updateCategory(CategoryRequest categoryRequest, Category category) {
        category.setName(categoryRequest.name());
        category.setDescription(categoryRequest.description());
    }

}
