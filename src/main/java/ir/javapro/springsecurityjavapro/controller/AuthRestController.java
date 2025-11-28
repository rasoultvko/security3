package ir.javapro.springsecurityjavapro.controller;

import ir.javapro.springsecurityjavapro.dto.UserRestLoginRequest;
import ir.javapro.springsecurityjavapro.dto.UserRestLoginResponse;
import ir.javapro.springsecurityjavapro.dto.UserSaveRequest;
import ir.javapro.springsecurityjavapro.model.Role;
import ir.javapro.springsecurityjavapro.model.User;
import ir.javapro.springsecurityjavapro.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Collections;

@RestController
@RequiredArgsConstructor
@RequestMapping("/restf")
public class AuthRestController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<?> register(@RequestBody @Valid UserSaveRequest userSaveRequest) {

        if (userService.existByUsername(userSaveRequest.username())){
            return ResponseEntity.badRequest().body("Username alredy exists");
        }

        User user = User.builder()
                .username(userSaveRequest.username())
                .password(passwordEncoder.encode(userSaveRequest.password()))
                .enabled(true)
                .role(Collections.singletonList(Role.USER)) // نقش مناسب
                .build();

        userService.save(user);

        return ResponseEntity.ok("User created successfully");
    }

   /* @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserRestLoginRequest request) {

        // این متد در UserService وجود دارد و JWT تولید می‌کند
        UserRestLoginResponse response = userService.login(request);

        return ResponseEntity.ok(response);
    }*/

}
