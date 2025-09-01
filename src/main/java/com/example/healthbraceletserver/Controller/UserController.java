package com.example.healthbraceletserver.Controller;

import com.example.healthbraceletserver.Service.ClientService;
import com.example.healthbraceletserver.dto.CreatePatientInput;
import com.example.healthbraceletserver.dto.LoginClientInput;
import com.example.healthbraceletserver.dto.RegisterClientInput;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "bracelet")
@CrossOrigin(maxAge = 3600)
public class UserController {
    private final ClientService service;

    @Autowired
    public UserController(ClientService service) {
        this.service = service;
    }

    @PostMapping(consumes = "application/json",path="/login")
    public String checkUser(@RequestBody LoginClientInput input) {
        return service.loginUser(input);
    }

    @PostMapping(consumes = "application/json", path = "/register")
    public String registerUser(@RequestBody RegisterClientInput input) {
        return service.registerUser(input);
    }


}