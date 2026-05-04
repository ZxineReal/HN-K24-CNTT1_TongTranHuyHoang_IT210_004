package com.example.test3.controller;

import com.example.test3.model.KeyboardPart;
import com.example.test3.service.IComponentCategoryService;
import com.example.test3.service.IKeyboardPartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class KeyboardPartController {
    private final IKeyboardPartService keyboardPartService;
    private final IComponentCategoryService componentCategoryService;

    @GetMapping
    public String keyboardPart(Model model) {
        model.addAttribute("keyboardParts", keyboardPartService.findAll());
        model.addAttribute("componentCategories", componentCategoryService.findAll());
        return "home";
    }

    @GetMapping("/keyboard-part/add")
        public String add(Model model) {
            model.addAttribute("keyboardPart", new KeyboardPart());
            model.addAttribute("componentCategories", componentCategoryService.findAll());
            return "keyboardPart-form";
        }

    @PostMapping("/keyboard-part/add")
    public String add(
            @Valid @ModelAttribute("keyboardPart") KeyboardPart keyboardPart,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            model.addAttribute("componentCategories", componentCategoryService.findAll());
            return "keyboardPart-form";
        }
        keyboardPartService.save(keyboardPart);
        return "redirect:/";
    }

    @GetMapping("/keyboard-part/edit/{id}")
    public String edit(
        @PathVariable Long id, Model model
    ) {
    KeyboardPart keyboardPart = keyboardPartService.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid artwork Id:" + id));
        model.addAttribute("keyboardPart", keyboardPart);
        model.addAttribute("componentCategories", componentCategoryService.findAll());
        return "keyboardPart-form";
    }

    @PostMapping("/keyboard-part/update/{id}")
    public String update(
        @PathVariable Long id,
        @Valid @ModelAttribute("keyboardPart") KeyboardPart keyboardPart,
        BindingResult result,
        Model model
    ) {
        if (result.hasErrors()) {
            model.addAttribute("componentCategories", componentCategoryService.findAll());
            return "keyboardPart-form";
        }
        keyboardPart.setId(id);
        keyboardPartService.save(keyboardPart);
        return "redirect:/";
    }

    @GetMapping("/keyboard-part/delete/{id}")
        public String delete(
                @PathVariable Long id
        ) {
            keyboardPartService.deleteById(id);
            return "redirect:/";
        }
}
