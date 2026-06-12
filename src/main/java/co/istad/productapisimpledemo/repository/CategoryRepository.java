package co.istad.productapisimpledemo.repository;

import co.istad.productapisimpledemo.entity.Category;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    Boolean existsByName(String name);
    Optional<Category> findByIdAndIsDeletedFalse(Long id);
    Page<Category> findAllByIsDeletedFalse(Pageable pageable);
    Optional<Category> findByNameAndIsDeletedFalse(String name);
}
