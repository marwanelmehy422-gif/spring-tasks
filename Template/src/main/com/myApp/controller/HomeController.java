package main.com.myApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.Period;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String basePath() {
        return "home";
    }

    @RequestMapping("/home")
    public String showHomePage() {
        //businbess logic@
        return "homePage";
    }

    @RequestMapping("/resultPage")
    public String showResultPage(@RequestParam("yearField") String year, @RequestParam("monthField") String month, @RequestParam("dayField") String day, Model model) {

//        String year = request.getParameter("yearField");
//        String month = request.getParameter("monthField");
//        String day = request.getParameter("dayField");

        Period age = calcAge(Integer.parseInt(year), Integer.parseInt(month), Integer.parseInt(day));

        model.addAttribute("yearKey", age.getYears());
        model.addAttribute("monthKey", age.getMonths());
        model.addAttribute("dayKey", age.getDays());
        return "resultPage";
    }

    public Period calcAge(int year, int month, int day) {
        LocalDate today = LocalDate.now();
        LocalDate birthDay = LocalDate.of(year, month, day);

        if (birthDay.isAfter(today)) {
            System.out.println("user can not be born in the future dah!");
            throw new IllegalArgumentException("user can not be born in the future dah!");
        } else {
            return Period.between(birthDay, today);
        }
    }
}
