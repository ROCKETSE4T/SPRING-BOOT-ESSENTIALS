package com.enzo.rocketseat.vacancy_management.ioc_di;

import org.springframework.stereotype.Component;

@Component
public class MyComponent {
    public String callMyComponentMethod(){
        return "My own spring management component";
    }
}
