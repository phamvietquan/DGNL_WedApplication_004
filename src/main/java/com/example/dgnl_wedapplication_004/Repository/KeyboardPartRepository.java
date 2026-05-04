package com.example.dgnl_wedapplication_004.Repository;

import com.example.dgnl_wedapplication_004.Entity.KeyboardPart;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KeyboardPartRepository extends JpaRepository<KeyboardPart, Long> {
    Page<KeyboardPart> findByPartNameContainingIgnoreCase(String keyword, Pageable pageable);
    Page<KeyboardPart> findByCategoryId(Long categoryId, Pageable pageable);
    Page<KeyboardPart> findByPartNameContainingIgnoreCaseAndCategoryId(String keyword, Long categoryId, Pageable pageable);
}
