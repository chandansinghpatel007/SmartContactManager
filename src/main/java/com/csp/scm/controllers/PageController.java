package com.csp.scm.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.csp.scm.entities.User;
import com.csp.scm.payloads.AlertMessage;
import com.csp.scm.payloads.AlertType;
import com.csp.scm.payloads.UserForm;
import com.csp.scm.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class PageController {
    private static final Logger logger = LoggerFactory.getLogger(PageController.class);
    private final UserService userService;
    
    public PageController(UserService userService) {
        this.userService = userService;
    }

    //Home Page
    @GetMapping("/home")
    public String getHomePage(Model model){
        logger.info("This is home page");
        model.addAttribute("name", "Chandan Singh");
        model.addAttribute("gitLink", "https://github.com/chandansinghpatel007");
        return "home";
    }
    
     //Service Page
    @GetMapping("/service")
    public String getServicePage() {
        logger.info("This is service page");
        return "service";
    }

    //Contact Page
    @GetMapping("/contact")
    public String getContactPage() {
        logger.info("This is contact page");
        return "contact";
    }
    
    //About Page
    @GetMapping("/about")
    public String getAboutPage() {
        logger.info("This is about page");
        return "about";
    }
    
    //Login Page
    @GetMapping("/login")
    public String getLoginPage() {
        logger.info("This is login page");
        return "login";
    }
    
    //Sign Up Page
    @GetMapping("/signup")
    public String getSignupPage(Model model) {
        logger.info("This is Sign Up page");
        UserForm userForm = new UserForm();
        model.addAttribute("userForm", userForm);
        return "signup";
    }
    
     //Process User Register form
    @PostMapping("/register")
    public String processRegisterForm(@Valid @ModelAttribute UserForm userForm, BindingResult result, HttpSession httpSession) {
        logger.info("This is process the form page"); 
        if (result.hasErrors()) {
            return "signup"; // return back to form with errors
        }
        //Save User
        User saveUser = userService.saveUser(userForm);
        logger.info("User saved{}", saveUser);
        //Alert Message
        AlertMessage alertMessage = AlertMessage.builder()
            .alertMessage("Registration Successful")
            .alertType(AlertType.green)
            .build();
        httpSession.setAttribute("alertMessage", alertMessage);
        return "redirect:/signup";
    }
}
