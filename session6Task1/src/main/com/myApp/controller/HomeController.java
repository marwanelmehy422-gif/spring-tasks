package main.com.myApp.controller;

import main.com.myApp.model.UserModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;

@Controller
public class HomeController
{

    @RequestMapping("/")
    public String showForm(Model model) {
        model.addAttribute("user", new UserModel());
        return "registration";
    }

    @RequestMapping("/Done")
    public String submitForm(@ModelAttribute("user") UserModel user, Model model) {
        model.addAttribute("user", user);
        return "result";
    }
 }