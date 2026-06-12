package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.advisor.ResourceAlreadyExistException;
import co.istad.productapisimpledemo.dto.CategoryRequest;
import co.istad.productapisimpledemo.dto.CategoryResponse;
import co.istad.productapisimpledemo.entity.Category;
import co.istad.productapisimpledemo.mapper.CategoryMapper;
import co.istad.productapisimpledemo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryMapper categoryMapper;
    private final CategoryRepository categoryRepository;

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        // map from request to entity
        // derived query
        if(categoryRepository.existsByName(request.name())){
            throw new ResourceAlreadyExistException("Category with name = "+request.name()+" already exists");
        }
        Category category = categoryMapper.toEntity(request);
        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    @Override
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {
        // Partial updates
        Category category = categoryRepository.findByIdAndIsDeletedFalse(id)
            .orElseThrow(() -> new NoSuchElementException(
                "Category with id = " + id + "not found"
            ));
        categoryMapper.updateCategoryFromRequest(request, category);
        return categoryMapper.toResponse(categoryRepository.save(category));
    }
// soft delete

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findByIdAndIsDeletedFalse(id)
            .orElseThrow(() -> new NoSuchElementException(
                "Category with id = " + id + "not found"
            ));
        category.setIsDeleted(true);
        categoryRepository.save(category);
    }

    @Override
    public Page<CategoryResponse> findAll(Pageable pageable) {
        return categoryRepository.findAllByIsDeletedFalse(pageable)
                .map(categoryMapper::toResponse);
    }

    @Override
    public CategoryResponse findById(Long id) {
        return categoryRepository.findByIdAndIsDeletedFalse(id)
            .map(categoryMapper::toResponse)
            .orElseThrow(() -> new NoSuchElementException(
                "Category with id = " + id + "not found"
            ));
    }

    @Override
    public CategoryResponse findByName(String name) {
        return categoryRepository.findByNameAndIsDeletedFalse(name)
            .map(categoryMapper::toResponse)
            .orElseThrow(() -> new NoSuchElementException(
                "Category with name = " + name + "not found"
            ));
    }
}
