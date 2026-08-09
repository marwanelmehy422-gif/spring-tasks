package main.com.myApp.controller;

import main.com.myApp.model.UserFormModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.Arrays;

@Controller
public class UserFormController {

    @RequestMapping(value = "/")
    public String showForm(Model model) {
        UserFormModel form = new UserFormModel();


        model.addAttribute("user", form);
        return "userForm";
    }

    @RequestMapping(value = "/userForm")
    public String submitForm(@ModelAttribute("user") UserFormModel form, Model model) {
        model.addAttribute("user", form);
        return "result";
    }
}