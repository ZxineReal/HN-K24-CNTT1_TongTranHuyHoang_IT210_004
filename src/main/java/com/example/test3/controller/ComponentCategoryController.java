package com.example.test3.controller;

import com.example.test3.model.ComponentCategory;
import com.example.test3.service.IComponentCategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class ComponentCategoryController {
    private final IComponentCategoryService componentCategoryService;

    @GetMapping("/component-categories")
    public String componentCategory(Model model) {
        model.addAttribute("componentCategories", componentCategoryService.findAll());
        return "component-category";
    }

    @GetMapping("/component-categories/add")
    public String add(Model model) {
        model.addAttribute("componentCategory", new ComponentCategory());
        return "component-category-form";
    }

    @PostMapping("/component-categories/add")
    public String add(
            @Valid @ModelAttribute("componentCategory") ComponentCategory componentCategory,
            BindingResult result
    ) {
        if (result.hasErrors()) {
            return "component-category-form";
        }
        componentCategoryService.save(componentCategory);
        return "redirect:/component-categories";
    }

    @GetMapping("/component-categories/edit/{id}")
    public String edit(
            @PathVariable Long id, Model model
    ) {
        ComponentCategory componentCategory = componentCategoryService.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid component Id:" + id));
        model.addAttribute("componentCategory", componentCategory);
        return "component-category-form";
    }

    @PostMapping("/component-categories/update/{id}")
    public String update(
            @PathVariable Long id,
            @Valid @ModelAttribute("componentCategory") ComponentCategory componentCategory,
            BindingResult result
    ) {
        if (result.hasErrors()) {
            return "component-category-form";
        }
        componentCategory.setId(id);
        componentCategoryService.save(componentCategory);
        return "redirect:/component-categories";
    }

    @GetMapping("/component-categories/delete/{id}")
    public String delete(
            @PathVariable Long id
    ) {
        componentCategoryService.deleteById(id);
        return "redirect:/component-categories";
    }
}
