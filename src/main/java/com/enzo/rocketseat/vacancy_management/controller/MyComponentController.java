package com.enzo.rocketseat.vacancy_management.controller;

import com.enzo.rocketseat.vacancy_management.ioc_di.MyComponent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/myComponent")
public class MyComponentController {

    @Autowired
    MyComponent myComponent;

//    public MyComponentController(){
//        this.myComponent = myComponent;
//    }

    @GetMapping
    public String callingMyComponent(){
        return  myComponent.callMyComponentMethod();
    }
}
