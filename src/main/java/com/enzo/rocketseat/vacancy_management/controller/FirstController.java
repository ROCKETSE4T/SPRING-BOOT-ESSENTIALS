package com.enzo.rocketseat.vacancy_management.controller;


import com.enzo.rocketseat.vacancy_management.domain.User;
import com.enzo.rocketseat.vacancy_management.dto.UserRequestDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;


@RestController // Bean Gerenciado pelo Spring | Rest Controller ( HTTPS, HTTP);

@RequestMapping("/api")// Mapeia o recurso base do controller;

public class FirstController {

    @GetMapping("/{id}") // Indica o method para acionar a funcionalidade ( GET )

    public Long pathVariableMethod(@PathVariable Long id){
        return id;
    }

    @GetMapping("/query")
    public String queryParamsMethod(@RequestParam(value = "size", defaultValue = "10") String size){
        return  String.format("Número de registros retornados: %s", size);
    }

    @GetMapping("/queryMap")
    public String queryParamsWithObjectMethod(@RequestParam Map<String, String> queryParams){
        String section = queryParams.get("section");
        String quantity = queryParams.get("quantity");
        String type = queryParams.get("type");

        return String.format("Section: %s - Quantity: %s - Type: %s", section, quantity, type);
    }

    @PostMapping("/requestBodyMap")
    public String requestBodyMethodWithMap(@RequestBody Map<String, String> body) {
        return body.toString();
    }

    @PostMapping("/requestBodyDto")
    public String requestBodyMethodWithDto(@RequestBody UserRequestDto body) {
        return body.name();
    }


    @GetMapping("/requestHeaderMap")
    public String requestHeader(@RequestHeader Map<String, String> headers) {
        return headers.toString();
    }

    @GetMapping("/requestHeader")
    public String requestHeader(@RequestHeader("cookie") String cookie) {
        return cookie;
    }


    @PostMapping("/responseEntity")
    public ResponseEntity<Object> responseEntityMethod(@RequestBody UserRequestDto body) {
        System.out.println(body.name());
        if (body.name() != null){
            User user = new User(UUID.randomUUID(), body.name());
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        }

        return ResponseEntity.badRequest().body("Impossível criar o usuário!");

    }




}
