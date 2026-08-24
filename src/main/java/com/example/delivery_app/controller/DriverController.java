package com.example.delivery_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.delivery_app.entity.Driver;
import com.example.delivery_app.service.DriverService;

@Controller
@RequestMapping("/admin/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    // 一覧表示
    @GetMapping
    public String list(Model model) {
        model.addAttribute("drivers", driverService.findAll());
        return "driver-list";
    }

    // 新規登録画面の表示
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("driver", new Driver());
        return "driver-form";
    }

    // 新規登録の処理
    @PostMapping
    public String create(@ModelAttribute Driver driver) {
        driverService.save(driver);
        return "redirect:/admin/drivers";
    }

    // 編集画面の表示
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("driver", driverService.findById(id));
        return "driver-form";
    }

    // 削除の処理
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        driverService.deleteById(id);
        return "redirect:/admin/drivers";
    }
}