package com.javabycode.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloWorldController {
    @RequestMapping("/hello")
    public String hello(Model model, @RequestParam(value="name", required=false, defaultValue="test") String name) {
        
        String message="You just create Spring Boot Example successfully";
        model.addAttribute("name", name);
        model.addAttribute("message", message);
        
        return "hello";

    }
    
    @RequestMapping("/hello1")
    public String hello1(Model model, @RequestParam(value="name", required=false, defaultValue="kumar") String name) {
        
        String message="You just Created your own api";
        model.addAttribute("name", name);
        model.addAttribute("message", message);
        model.addAttribute("extra","adding the new extra message");
        return "noresponse";
    }

    @RequestMapping("/testapi")
    public String getStart(Model model, @RequestParam(value="name", required=false, defaultValue="venky") String name) {

        String message="welcome to my Homepage";
        model.addAttribute("name", name);
        model.addAttribute("message", message);
        model.addAttribute("test","testing");

        return "hello1";
    }
    
    @RequestMapping("/newapi")
    public String getStart1(Model model, @RequestParam(value="name", required=false, defaultValue="NEW API") String name) {

        String message="welcome to my Homepage";
        model.addAttribute("name", name);
        model.addAttribute("message", message);

        return "image";
        
    }
    
    @RequestMapping("/result")
    public String test(Model model,@RequestParam(value="name", required=false, defaultValue="result")String name) {
    	model.addAttribute("name","resultname");
    	model.addAttribute("message","This i sthe result REST API");
    	model.addAttribute("status", "Sucess");
    	model.addAttribute("api", "I have created the GET REST API");
    	return "false";
    }
    
    @RequestMapping("/test")
    public String testapi(Model model,@RequestParam(value="name", required=false, defaultValue="TEST_API")String name) {
    	model.addAttribute("message","This i sthe TEST REST API");
    	model.addAttribute("status", "Sucess");
    	model.addAttribute("api", "I have created the GET REST API");
    	return "hello";
    }
    // New APIs
    @RequestMapping("/hostel")
    public String hostelInfo(Model model) {
        model.addAttribute("imageUrl", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR77CoceqL63Q_59Vv-okUNAVVX-m1Hl7R9xg&s");
        model.addAttribute("info", "Our private hostel offers a perfect blend of comfort, convenience, and security. Located in a prime area, it features spacious rooms, modern amenities, 24/7 security, high-speed internet, and a friendly community atmosphere. Whether you're a student, a working professional, or a traveler, our hostel provides a home away from home experience. Join us for a secure and enjoyable stay.");
        return "hostel";
    }

    @RequestMapping("/register")
    public String registerForm() {
        return "register";
    }

    @RequestMapping("/thankyou")
    public String thankYou() {
        return "thankyou";
    }
    // API for Dynamic Message (GET Request)
    @RequestMapping("/newapi1")
    public String getDynamicApi(Model model, @RequestParam(value="name", required=false, defaultValue="NEW API") String name) {
        String message="Welcome to my Homepage, " + name;
        model.addAttribute("name", name);
        model.addAttribute("message", message);
        return "hostel";
    }
}



