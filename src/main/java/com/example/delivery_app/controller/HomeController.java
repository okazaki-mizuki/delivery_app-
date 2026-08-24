package com.example.delivery_app.controller;


import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.delivery_app.entity.User;
import com.example.delivery_app.repository.UserRepository;

@Controller
public class HomeController {
	
	private final UserRepository userRepository;
	
	public HomeController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	

    @GetMapping("/")
    public String home(Authentication authentication, Model model) {
    	
    	User loginUser = userRepository.findByUsername(authentication.getName())
    			.orElseThrow(() -> new IllegalStateException("ログインユーザーが見つかりません"));
    	
    	model.addAttribute("loginUser", loginUser);
        return "home";
    }
}