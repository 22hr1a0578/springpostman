package com.example.postman1.controller;

import com.example.postman1.entity.Bca;
import com.example.postman1.service.BcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class StudentController {
    @Autowired
    private BcaService bcaService;
    @GetMapping("welcome")
    public String welcome(){

        return "ur welcome";
    }
    @GetMapping("/home/{name}")
    public String we(@PathVariable String name){
        return "hi "+name;
    }
    @GetMapping("/view")
    public List<Bca> v() {
        return bcaService.getALL();
    }


}
