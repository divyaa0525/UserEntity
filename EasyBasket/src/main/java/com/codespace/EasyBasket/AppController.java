package com.codespace.EasyBasket;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AppController {

    @RequestMapping("/homepage")
    public String homePage(Model model) {
        model.addAttribute("message", "Kumar");
        return "home-page";
    }
}
