package com._sumandey.grocery_management_system.application.health;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class healthController {
    @GetMapping("/health")
    public ResponseEntity<healthResponseDto> healthCheck(){
        return ResponseEntity.ok(new healthResponseDto("Success"));
    }
}
