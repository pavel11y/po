package org.example.pc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Запрос на аутентификацию")
public class AuthRequest {

    @Schema(description = "Логин пользователя", example = "admin")
    @NotBlank(message = "Login is required")
    private String username;

    @Schema(description = "Пароль", example = "admin123")
    @NotBlank(message = "Password is required")
    private String password;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}