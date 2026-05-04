package com.example.dgnl_wedapplication_004.Controller;

import com.example.dgnl_wedapplication_004.Entity.KeyboardPart;
import com.example.dgnl_wedapplication_004.Entity.ComponentCategory;
import com.example.dgnl_wedapplication_004.Repository.ComponemtCategoryRepository;
import com.example.dgnl_wedapplication_004.Service.KeyboardPartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/keyboard-part")
public class KeyboardPartController {
    @Autowired
    private KeyboardPartService keyboardPartService;
    @Autowired
    private ComponemtCategoryRepository componemtCategoryRepository;

    @GetMapping
    public String list(Model model,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(required = false) String keyword,
                       @RequestParam(required = false) Long categoryId) {
        model.addAttribute("page", keyboardPartService.getAll(page, keyword, categoryId));
        model.addAttribute("categories", componemtCategoryRepository.findAll());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        return "list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("part", new KeyboardPart());
        model.addAttribute("categories", componemtCategoryRepository.findAll());
        return "form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("part", keyboardPartService.findById(id));
        model.addAttribute("categories", componemtCategoryRepository.findAll());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute KeyboardPart keyboardPart,
                       @RequestParam(value = "file", required = false) MultipartFile file,
                       @RequestParam(value = "category.id", required = false) Long categoryId,
                       BindingResult result, Model model) throws IOException {
        if (categoryId != null) {
            ComponentCategory category = componemtCategoryRepository.findById(categoryId).orElse(null);
            keyboardPart.setCategory(category);
        }
        
        if (file != null && !file.isEmpty()) {
            String filename = file.getOriginalFilename();
            String uploadDir = "upload/";
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            String path = uploadDir + filename;
            file.transferTo(new File(path));
            keyboardPart.setPartImage(filename);
        }
        
        if (result.hasErrors()) {
            model.addAttribute("categories", componemtCategoryRepository.findAll());
            return "form";
        }
        
        keyboardPartService.save(keyboardPart);
        return "redirect:/keyboard-part";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        keyboardPartService.delete(id);
        return "redirect:/keyboard-part";
    }
}
