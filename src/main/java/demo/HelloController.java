package demo;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {

    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @PostMapping("/users")
    public User createUser(@RequestParam String name) {
        return helloService.createUser(name);
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return helloService.getUsers();
    }
}