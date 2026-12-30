package com.demo.stu;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class WelcomeController {

    private final WelcomeService service;

    public WelcomeController(WelcomeService service) {
        this.service = service;
    }

    @GetMapping("/welcome")
    public String sayWelcome() {
        return service.getWelcomeMessage();
    }

    // GET all messages: http://localhost:8080/welcome/all
    @GetMapping("/welcome/all")
    public List<String> getAllWelcome() {
        return service.getAllWelcomeMessages();
    }

    // Dynamic URL: http://localhost:8080/welcome/1
    @GetMapping("/welcome/{id}")
    public String sayWelcomeById(@PathVariable int id) {
        return service.getWelcomeMessageById(id);
    }

    // POST: add a new message (the text is sent in the request body)
    @PostMapping("/welcome")
    public String addWelcome(@RequestBody String message) {
        int id = service.addWelcomeMessage(message);
        return "Added at id " + id;
    }

    // PUT: replace the message at this id
    @PutMapping("/welcome/{id}")
    public String updateWelcome(@PathVariable int id, @RequestBody String message) {
        service.updateWelcomeMessage(id, message);
        return "Updated id " + id;
    }

    // DELETE: remove the message at this id
    @DeleteMapping("/welcome/{id}")
    public String deleteWelcome(@PathVariable int id) {
        service.deleteWelcomeMessage(id);
        return "Deleted id " + id;
    }
}
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//
//@RestController                                  // 3. Tells Spring: "This handles web requests"
//public class WelcomeController {                 // 4. Class declaration
//
//    private final WelcomeService service;        // 5. Declaring the worker variable
//
//    public  WelcomeController(WelcomeService service){  // 6. Constructor (Dependency Injection)
//        this.service = service;
//    }
//
//
//
//    @GetMapping("/welcome")                      // 7. Listens for URL: http://localhost:8080/welcome
//    public String sayWelcome() {                 // 8. Method that runs when URL is hit
//        return service.getWelcomeMessage();     // 9. Delegating the work to the Service!
//    }
//}



/*
public class MyController {

    // 1. We declare the empty locker
    private final WelcomeService service;

    // 2. The Constructor: This is where the magic happens!
    public MyController(WelcomeService injectedService) {
        // 3. We take the object given to us and put it in the locker
        this.service = injectedService;
    }
}
*/