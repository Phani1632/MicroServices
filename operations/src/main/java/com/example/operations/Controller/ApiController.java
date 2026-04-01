package com.example.operations.Controller;

import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.operations.Entities.Request;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.ResponseBody;


@RestController
public class ApiController {

    @Autowired
    public WebClient client;

    @PostMapping("/add")
    public int addMethod(@RequestBody Request entity) {
        //TODO: process POST request
        String url = "lb://ADDITION-SERVICE/add";
        int response = client.post().uri(url).bodyValue(entity).retrieve().bodyToMono(Integer.class).block();
        return response;    
    }

    @PostMapping("/substract")
    public int substractMethod(@RequestBody Request entity) {
        //TODO: process POST request
        String url = "lb://SUBTRACTION-SERVICE/substract";
        int response = client.post().uri(url).bodyValue(entity).retrieve().bodyToMono(Integer.class).block();
        return response;
    }
    
    
}
