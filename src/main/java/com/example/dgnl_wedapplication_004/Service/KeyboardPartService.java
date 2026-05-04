package com.example.dgnl_wedapplication_004.Service;

import com.example.dgnl_wedapplication_004.Entity.KeyboardPart;
import org.springframework.data.domain.Page;

public interface KeyboardPartService {
    Page<KeyboardPart> getAll(int page, String keyword, Long categoryId);
    KeyboardPart save(KeyboardPart part);
    KeyboardPart findById(Long id);
    void delete(Long id);
}
