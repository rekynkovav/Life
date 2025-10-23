package ru.suveren.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.suveren.entity.User;
import ru.suveren.repositories.UserRepository;

@Controller
//@RequestMapping("/main")
public class MainController {


    @Autowired
    private UserRepository userRepository;


    public User saveUser(User user){
        return userRepository.save(user);
    }


    @GetMapping ("/index")
    public String indexRequest(){
        return "index";
    }

    @GetMapping("/form")
    public String formRequest(){
        return "form";
    }

    @PostMapping ("/form")// перехватываем ответ фронта и сохраняем данные
    public String saveForm(@ModelAttribute(value = "user") User user){
        userRepository.save(user);
        return "redirect:/index";
    }

    @GetMapping("/adduser")// перехватываем запрос заполняем юзера
    public String addUser(Model model){
        User user = new User(null, null);
        model.addAttribute("user",user);
        return "adduser";
    }
}
