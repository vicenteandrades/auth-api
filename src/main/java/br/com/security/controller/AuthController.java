package br.com.security.controller;

import br.com.security.dto.request.AuthRequestDTO;
import br.com.security.dto.request.RegisterUserRequestDTO;
import br.com.security.dto.send.AuthResponseDTO;
import br.com.security.dto.send.RegisterUserResponseDTO;
import br.com.security.infra.security.TokenConfig;
import br.com.security.model.User;
import br.com.security.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenConfig tokenConfig;

    public AuthController(UserRepository repository, PasswordEncoder encoder, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, TokenConfig tokenConfig) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenConfig = tokenConfig;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody AuthRequestDTO authRequest){

        UsernamePasswordAuthenticationToken userPass =
                new UsernamePasswordAuthenticationToken(authRequest.login(), authRequest.password());

        Authentication authentication = authenticationManager.authenticate(userPass);
        User user = (User) authentication.getPrincipal();
        String token = tokenConfig.generateToken(user);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new AuthResponseDTO(token));
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponseDTO> register(@Valid @RequestBody RegisterUserRequestDTO registerRequest){
        User newUser = new User();

        newUser.setEmail(registerRequest.email());
        newUser.setLogin(registerRequest.login());
        newUser.setPassword(passwordEncoder.encode(registerRequest.password()));
        newUser.setRole(registerRequest.role());

        repository.save(newUser);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new RegisterUserResponseDTO(registerRequest.login(), registerRequest.email()));
    }
}
