package ru.student.smartcart.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.student.smartcart.dto.AuthRequest;
import ru.student.smartcart.dto.AuthResponse;
import ru.student.smartcart.dto.RegisterRequest;
import ru.student.smartcart.entity.Cart;
import ru.student.smartcart.entity.User;
import ru.student.smartcart.exception.BadRequestException;
import ru.student.smartcart.model.Role;
import ru.student.smartcart.repository.CartRepository;
import ru.student.smartcart.repository.UserRepository;
import ru.student.smartcart.security.JwtService;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username()) || userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Username or email already exists");
        }
        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setPhone(request.phone());
        user.setRole(Role.USER);
        userRepository.save(user);

        Cart cart = new Cart();
        cart.setUser(user);
        cartRepository.save(cart);

        return new AuthResponse(jwtService.generate(user.getUsername(), user.getRole().name()));
    }

    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        User user = userRepository.findByUsername(request.username()).orElseThrow();
        return new AuthResponse(jwtService.generate(user.getUsername(), user.getRole().name()));
    }
}
