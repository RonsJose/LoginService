package ie.atu.loginservice.controller;

import ie.atu.loginservice.model.User;
import ie.atu.loginservice.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class LoginController {
    private final LoginService loginService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User register) {
        return ResponseEntity.ok(loginService.register(register));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User login) {
        return ResponseEntity.ok(loginService.login(login));
    }
}
