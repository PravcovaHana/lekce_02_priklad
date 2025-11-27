package cz.czechitas.java2webapps.lekce2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Controller
public class MainController {

    private final Random random = new Random();


    @GetMapping(value ="/hodKostkou", produces = "text/plain") // mapovani URL
    public ModelAndView hodKostkou() {
        ModelAndView modelAndView = new ModelAndView("kostka");
        modelAndView.addObject("hodnota", getCisloNaKostce());
        return modelAndView;
    }


    private int getCisloNaKostce() {
       return random.nextInt(6) + 1;
    }
}
