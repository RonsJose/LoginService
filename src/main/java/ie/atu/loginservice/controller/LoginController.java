package ie.atu.loginservice.controller;

import ie.atu.loginservice.dto.Login;
import ie.atu.loginservice.dto.Register;
import ie.atu.loginservice.dto.Response;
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
    public ResponseEntity<String> register(@RequestBody Register request) {
        return ResponseEntity.ok(loginService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<Response> login(@RequestBody Login request) {
        return ResponseEntity.ok(loginService.login(request));
    }
}
