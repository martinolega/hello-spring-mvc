package org.lessons.java.spring_intro.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDateTime;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequestMapping("/")
public class FirstController {

    @GetMapping("index")
    public String index() {
        System.out.println("INDEX CALLED");
        return "index";
    }

    @GetMapping("")
    public String home(@RequestParam(name = "name", defaultValue = "User") String name, Model model) {
        System.out.println("HOME CALLED!");
        model.addAttribute("name", name);
        model.addAttribute("dateTime", LocalDateTime.now());
        return "main";
    }

    @GetMapping("list/{id}")
    public String list(@PathVariable("id") int id, Model model) {
        System.out.println("LIST CALLED!");
        model.addAttribute("id", id);
        return "list";
    }
}