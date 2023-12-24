package cz.cvut.ear.privatelib.rest;

import cz.cvut.ear.privatelib.model.User;
import cz.cvut.ear.privatelib.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/register")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * registers new user
     * @param user
     * @return
     */
    @PostMapping
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        if (userService.exists(user.getUsername())) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        userService.persist(user);
        return ResponseEntity.ok("User registered successfully");
    }
}
