package com.Friendbook.in.Friendbook.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class WebController {

    @GetMapping("/register") // This maps the root path
    public String showRegistrationForm () {
        return "registration";
    }

    @GetMapping("/edit-profile")
    public String showEditProfilePage(){
        return "edit-profile";
    }
    @GetMapping("/") // This maps the root path
    public String showHomePage () {
        return "index";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "user_login";
    }

    @GetMapping("/profile")
    public String showProfilePage(){
        return "profile";
    }

   @GetMapping("/success")
    public String success_page(){
        return "success";
   }

   @GetMapping("/error")
    public String error_page(){
        return "error";
   }

}
