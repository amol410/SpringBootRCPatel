package com.demo.stu;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class WelcomeRepository {

    // Temporary storage in memory: everything resets when the app restarts.
    // new ArrayList<>(...) is needed so that we can add and remove items.
    private List<String> messages = new ArrayList<>(Arrays.asList(
            "Welcome to Spring Boot!",
            "Hello from the Database!",
            "Spring Boot is awesome!"
    ));

    public String findWelcomeMessage() {
        return messages.get(0);
    }

    public List<String> findAllWelcomeMessages() {
        return messages;
    }

    // id is the position in the list: 0, 1 or 2
    public String findWelcomeMessageById(int id) {
        return messages.get(id);
    }

    // add() puts the message at the end and we return its position
    public int addWelcomeMessage(String message) {
        messages.add(message);
        return messages.size() - 1;
    }

    public void updateWelcomeMessage(int id, String message) {
        messages.set(id, message);
    }

    public void deleteWelcomeMessage(int id) {
        messages.remove(id);
    }
}
