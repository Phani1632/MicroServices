
package com.example.substraction.Controllers;

import org.springframework.web.bind.annotation.RestController;

import com.example.substraction.Entities.Request;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class ApiController {

    @PostMapping("/substract")
    public int subsMethod(@RequestBody Request entity) {
        //TODO: process POST request        
        return entity.getA()-entity.getB();
    }
    
}
