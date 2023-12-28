package cz.cvut.ear.privatelib.rest;

import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.web.authentication.NullRememberMeServices;
import org.springframework.ui.Model;
import cz.cvut.ear.privatelib.model.User;
import cz.cvut.ear.privatelib.service.SecurityService;
import cz.cvut.ear.privatelib.service.UserService;
import cz.cvut.ear.privatelib.validator.UserValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


@RestController
public class UserController {
    private SecurityService securityService;
    private final UserService userService;

    @Autowired
    private UserValidator userValidator;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/index")
    public String home(){
        return "index";
    }

    @PostMapping(value = "/register/")
    public ResponseEntity<String> register(@RequestBody User user) {
        userService.persist(user);
        //final HttpHeaders headers = RestUtils.createLocationHeaderFromCurrentUri("/current");
        return ResponseEntity.ok("User registered successfully");
    }

//    @GetMapping(value = "/register")
//    public String showRegistrationForm(Model model) {
//        //model.addAttribute("userForm", new User());
//        UserDto user = new UserDto();
//        model.addAttribute("user", user);
//        return "register";
//    }

    /*@PostMapping(value = "/register/save")
    public String registerUser(@ModelAttribute("userForm") User userForm, BindingResult bindingResult,
                               Model model){
        userValidator.validate(userForm, bindingResult);
        if(bindingResult.hasErrors()){
            return "register";
        }
        userService.persist(userForm);
        securityService.autoLogin(userForm.getUsername(), userForm.getConfirmPassword());
        return "redirect:/welcome";
    } */


//    @PostMapping("/register/save")
//    public String registration(@Valid @ModelAttribute("user") UserDto userDto,
//                               BindingResult result,
//                               Model model){
//        User existingUser = userService.findByUsername(userDto.getEmail());
//
//        if(existingUser != null && existingUser.getEmail() != null && !existingUser.getEmail().isEmpty()){
//            result.rejectValue("email", null,
//                    "There is already an account registered with the same email");
//        }
//
//        if(result.hasErrors()){
//            model.addAttribute("user", userDto);
//            return "/register";
//        }
//
//        //userService.persist(userDto);
//        return "redirect:/register?success";
//    }

    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String login(Model model, String error, String logout) {
        if(error!= null){
            model.addAttribute("error", "Username or password is incorrect");
        }
        if(logout!= null){
            model.addAttribute("message", "Logged out success");
        }
        return "login";
    }

    @RequestMapping(value = {"/", "/welcome"}, method = RequestMethod.GET)
    public String welcome(Model model) {
        return "welcome";
    }

    @RequestMapping(value = "/admin", method = RequestMethod.GET)
    public String admin(Model model){
        return "admin";
    }
}
