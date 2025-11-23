package com._sumandey.grocery_management_system.application.signup;

import com._sumandey.grocery_management_system.domain.user.UserBo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com._sumandey.grocery_management_system.domain.user.UserDomainService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SignupController {
    private final UserDomainService userDomainService;

    @PostMapping("/check-username")
    public ResponseEntity<CheckUsernameResponse> checkUsername(@RequestBody CheckUsernameRequest request) {
        boolean success = userDomainService.blockUsernameForSession(request.getUsername(), request.getSessionId());
        CheckUsernameResponse response = new CheckUsernameResponse(success);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponse> signup(@RequestBody SignupRequest request) {
        UserBo user = UserBo.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .build();

        try {
            UserBo createdUser = userDomainService.signup(user, request.getSessionId());
            SignupResponse response = new SignupResponse(createdUser.getId(), createdUser.getUsername());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}
