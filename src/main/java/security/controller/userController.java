package security.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import security.service.userService;

@RestController
public class userController {

    @Autowired
    private userService user;
    @GetMapping("/getUsers")
    public String getUser(){
        return user.getAllUser();
    }
}
