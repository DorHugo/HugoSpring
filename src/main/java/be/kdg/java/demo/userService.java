package be.kdg.java.demo;

import java.util.List;

public class userService {
    private List<User> users;

    public userService() {
        fillUsers();
    }

    private void fillUsers() {
        users = List.of(
                new User(1, "Alice", true),
                new User(2, "Bob", false),
                new User(3, "Charlie", true)
        );
    }

    public List<User> getUsers() {
        return users;
    }

    public User newUser(User user) {
        users.add(user);
        return user;
    }

    public User getUser(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
