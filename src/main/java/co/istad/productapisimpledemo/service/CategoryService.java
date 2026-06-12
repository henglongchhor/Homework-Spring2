package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.dto.CategoryRequest;
import co.istad.productapisimpledemo.dto.CategoryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;



public interface CategoryService {
    CategoryResponse createCategory(CategoryRequest request);
    CategoryResponse updateCategory(Long id,CategoryRequest request);
    void deleteCategory(Long id);
    // get all with Pagination ( follow products sample )
    // soft delete category ( changing the value of isDeleted )

    Page<CategoryResponse> findAll(Pageable pageable);
    CategoryResponse findById(Long id);
    CategoryResponse findByName(String name);

}
