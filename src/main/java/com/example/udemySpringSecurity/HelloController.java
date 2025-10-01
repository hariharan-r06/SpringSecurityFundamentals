package com.example.udemySpringSecurity;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    public String Hello(){
        return "Hello";
    }

}
