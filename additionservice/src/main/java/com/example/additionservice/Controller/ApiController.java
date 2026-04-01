package com.example.additionservice.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.additionservice.Entity.Request;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class ApiController {

    @PostMapping("/add")
    public int addMethod(@RequestBody Request entity) {
        //TODO: process POST request
        return entity.getA()+entity.getB();
    }
    

}
