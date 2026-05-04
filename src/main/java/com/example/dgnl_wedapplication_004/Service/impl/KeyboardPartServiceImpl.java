package com.example.dgnl_wedapplication_004.Service.impl;

import com.example.dgnl_wedapplication_004.Entity.KeyboardPart;
import com.example.dgnl_wedapplication_004.Repository.KeyboardPartRepository;
import com.example.dgnl_wedapplication_004.Service.KeyboardPartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class KeyboardPartServiceImpl implements KeyboardPartService {
    @Autowired
    private KeyboardPartRepository keyboardPartRepository;

    @Override
    public Page<KeyboardPart> getAll(int page, String keyword, Long categoryId) {
        Pageable pageable = PageRequest.of(page, 5);
        if (categoryId != null && keyword != null && !keyword.isEmpty()) {
            return keyboardPartRepository.findByPartNameContainingIgnoreCaseAndCategoryId(keyword, categoryId, pageable);
        }
        if (keyword != null && !keyword.isEmpty()) {
            return keyboardPartRepository.findByPartNameContainingIgnoreCase(keyword, pageable);
        }
        if (categoryId != null) {
            return keyboardPartRepository.findByCategoryId(categoryId, pageable);
        }
        return keyboardPartRepository.findAll(pageable);
    }

    @Override
    public KeyboardPart save(KeyboardPart keyboardPart) {
        return keyboardPartRepository.save(keyboardPart);
    }

    @Override
    public KeyboardPart findById(Long id) {
        return keyboardPartRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        keyboardPartRepository.deleteById(id);
    }
}
