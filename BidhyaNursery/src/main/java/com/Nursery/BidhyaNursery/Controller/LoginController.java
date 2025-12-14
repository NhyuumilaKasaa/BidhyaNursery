package com.Nursery.BidhyaNursery.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.Nursery.BidhyaNursery.Model.LoginModel;
import com.Nursery.BidhyaNursery.Repository.LoginRepository;

@RestController
public class LoginController {

     @Autowired
     private LoginRepository loginRepository;

     @PostMapping("/SignUp")
     public String signUp(
        @RequestParam String signup_email,
        @RequestParam String signup_password
     ){
        LoginModel login=new LoginModel();

        login.setSignup_email(signup_email);
        login.setSignup_password(signup_password);

        loginRepository.save(login);

        return "SignUpSuccessful";
     }
}
