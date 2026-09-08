package in.scalive.ApniDukaan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.ApniDukaan.dto.request.LoginRequestDTO;
import in.scalive.ApniDukaan.dto.request.UserRequestDTO;
import in.scalive.ApniDukaan.dto.response.ApiResponseDTO;
import in.scalive.ApniDukaan.dto.response.AuthResponseDTO;
import in.scalive.ApniDukaan.dto.response.UserResponseDTO;
import in.scalive.ApniDukaan.security.JwtUtil;
import in.scalive.ApniDukaan.security.SecurityCustomUserDetails;
import in.scalive.ApniDukaan.service.impl.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserService userService;

    @Autowired
    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponseDTO<UserResponseDTO>> register(@Valid @RequestBody UserRequestDTO dto) {
        UserResponseDTO created = userService.createUser(dto);
        return new ResponseEntity<>(ApiResponseDTO.success("Registered successfully", created), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponseDTO<AuthResponseDTO>> login(@Valid @RequestBody LoginRequestDTO dto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
        );

        UserResponseDTO userResponse = userService.getUserByEmail(dto.getEmail());
        String token = jwtUtil.generateToken(dto.getEmail(), userResponse.getId());

        AuthResponseDTO authResponse = AuthResponseDTO.builder()
                .token(token)
                .tokenType("Bearer")
                .user(userResponse)
                .build();

        return ResponseEntity.ok(ApiResponseDTO.success("Login successful", authResponse));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponseDTO<UserResponseDTO>> getCurrentUser(
            @org.springframework.security.core.annotation.AuthenticationPrincipal SecurityCustomUserDetails userDetails) {
        UserResponseDTO dto = userService.getUserByEmail(userDetails.getUsername());
        return ResponseEntity.ok(ApiResponseDTO.success(dto));
    }
}