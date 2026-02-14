package com.sifhat.DemoApp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController
public class Hello {

    @RequestMapping("/")
    public String greet(){
        return "Hello World, welcomee to sifhat";
    }
}
