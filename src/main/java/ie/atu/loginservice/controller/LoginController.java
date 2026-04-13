package ie.atu.loginservice.controller;

import ie.atu.loginservice.model.User;
import ie.atu.loginservice.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class LoginController {
    private final LoginService loginService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestParam String username, @RequestParam String password) {
        return ResponseEntity.ok(loginService.register(username,password));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User login) {
        return ResponseEntity.ok(loginService.login(login));
    }
}
