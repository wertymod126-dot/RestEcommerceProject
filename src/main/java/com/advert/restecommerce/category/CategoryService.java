package com.advert.restecommerce.category;

import com.advert.restecommerce.category.dto.CategoryRequest;
import com.advert.restecommerce.category.dto.CategoryResponse;
import com.advert.restecommerce.common.exception.ResourceAlreadyExistsException;
import com.advert.restecommerce.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Transactional
    public CategoryResponse create(CategoryRequest categoryRequest) {
        if (categoryRepository.existsByName(categoryRequest.name())) {
            throw new ResourceAlreadyExistsException("Category with name " + categoryRequest.name() + " already exists");
        }
        Category category = categoryMapper.toCategory(categoryRequest);
        categoryRepository.save(category);
        return categoryMapper.toCategoryResponse(category);
    }

    @Transactional(readOnly = true)
    public CategoryResponse getById(Long id) {
        Category category = findCategoryOrThrow(id);
        return categoryMapper.toCategoryResponse(category);
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> getAll() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
                .map(categoryMapper::toCategoryResponse)
                .toList();
    }

    @Transactional
    public CategoryResponse update(Long id,CategoryRequest categoryRequest) {
        Category category = findCategoryOrThrow(id);
        if (categoryRepository.existsByNameAndIdNot(categoryRequest.name(),id)) {
            throw new ResourceAlreadyExistsException("Category with name " + categoryRequest.name() + " already exists");
        }
        categoryMapper.updateCategory(categoryRequest, category);
        categoryRepository.save(category);
        return categoryMapper.toCategoryResponse(category);
    }

    @Transactional
    public CategoryResponse deleteById(Long id) {
        Category category = findCategoryOrThrow(id);
        categoryRepository.delete(category);
        return categoryMapper.toCategoryResponse(category);
    }

    // Helper methods
    @Transactional(readOnly = true)
    public Category findCategoryOrThrow(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category with id " + id + " not found"));
        return category;
    }

}
