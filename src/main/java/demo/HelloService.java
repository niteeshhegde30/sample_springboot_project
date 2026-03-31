package demo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HelloService {

    private final UserRepository userRepository;

    public HelloService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String name) {
        User user = new User();
        user.setName(name);
        return userRepository.save(user);
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }
}