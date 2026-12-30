package com.demo.stu;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WelcomeService {

    private final WelcomeRepository repository;

    public WelcomeService(WelcomeRepository repository) {
        this.repository = repository;
    }

    public String getWelcomeMessage() {
        return repository.findWelcomeMessage();
    }

    public List<String> getAllWelcomeMessages() {
        return repository.findAllWelcomeMessages();
    }

    public String getWelcomeMessageById(int id) {
        return repository.findWelcomeMessageById(id);
    }

    public int addWelcomeMessage(String message) {
        return repository.addWelcomeMessage(message);
    }

    public void updateWelcomeMessage(int id, String message) {
        repository.updateWelcomeMessage(id, message);
    }

    public void deleteWelcomeMessage(int id) {
        repository.deleteWelcomeMessage(id);
    }
}







//import org.springframework.stereotype.Service; // 2. Importing the Service annotation
//
////Create one object of this class and keep it ready
//@Service                                      // 3. Tells Spring: "This is a Worker, please manage it"
//public class WelcomeService {                 // 4. Class declaration
//
//    public String getWelcomeMessage() {       // 5. The method that does the actual work
//        return "Welcome to Spring Boot!";     // 6. The business logic (returning text)
//    }
//}
