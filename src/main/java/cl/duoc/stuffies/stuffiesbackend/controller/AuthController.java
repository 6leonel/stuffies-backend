package cl.duoc.stuffies.stuffiesbackend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // ===== DTOs internos =====

    public static class LoginRequest {
        public String username;
        public String password;
    }

    public static class UserDto {
        public String username;
        public String nombre;
        public String email;
        public String role;
        public String avatar;
    }

    public static class LoginResponse {
        public String token;
        public UserDto user;
    }

    // ===== POST /api/auth/login =====

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        // Usuario de prueba "quemado" para validar que todo funcione
        // username: adminstuffies
        // password: 1234
        if (!"adminstuffies".equals(request.username) || !"1234".equals(request.password)) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Credenciales inválidas"
            );
        }

        UserDto user = new UserDto();
        user.username = "adminstuffies";
        user.nombre = "Administrador Stuffies";
        user.email = "admin@stuffies.cl";
        user.role = "ADMIN";
        user.avatar = "https://ui-avatars.com/api/?name=Stuffies+Admin";

        LoginResponse resp = new LoginResponse();
        resp.token = "TOKEN_DE_MENTIRA_" + System.currentTimeMillis();
        resp.user = user;

        return resp;
    }
}
