package dev.mcp.server.tools;


import dev.mcp.server.domain.User;
import dev.mcp.server.repository.UserRepository;
import dev.mcp.server.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public Object login(@RequestBody Map<String, String> request,
                        HttpServletRequest httpRequest) {

        String email = request.get("email");

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        // ✅ Create session
        HttpSession session = httpRequest.getSession(true);

        return Map.of(
                "token", token,
                "sessionId", session.getId(),
                "user", user.getName(),
                "role", user.getRole().name()
        );
    }
}
