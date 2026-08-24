package com.example.delivery_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.delivery_app.entity.Destination;
import com.example.delivery_app.service.DestinationService;

@Controller
@RequestMapping("/admin/destinations")
public class DestinationController {

    private final DestinationService destinationService;

    public DestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    // 一覧表示
    @GetMapping
    public String list(Model model) {
        model.addAttribute("destinations", destinationService.findAll());
        return "destination-list";
    }

    // 新規登録画面の表示
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("destination", new Destination());
        return "destination-form";
    }

    // 新規登録の処理
    @PostMapping
    public String create(@ModelAttribute Destination destination) {
        destinationService.save(destination);
        return "redirect:/admin/destinations";
    }

    // 編集画面の表示
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("destination", destinationService.findById(id));
        return "destination-form";
    }

    // 削除の処理
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        destinationService.deleteById(id);
        return "redirect:/admin/destinations";
    }
}