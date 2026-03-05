package com.auth_service.interfaces.rest;

import com.auth_service.application.AuthService;
import com.auth_service.domain.model.User;
import com.auth_service.interfaces.rest.dto.ApiResponse;
import com.auth_service.interfaces.rest.dto.AuthResponse;
import com.auth_service.interfaces.rest.dto.ErrorResponse;
import com.auth_service.interfaces.rest.dto.LoginRequest;
import com.auth_service.interfaces.rest.dto.RegisterRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

        private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
        private static final String SERVICE_NAME = "auth-service";

        private final AuthService authService;

        public AuthController(AuthService authService) {
                this.authService = authService;
        }

        @PostMapping("/register")
        public ResponseEntity<ApiResponse<AuthResponse>> register(
                        @RequestBody @Valid RegisterRequest request,
                        HttpServletRequest httpRequest) {
                String traceId = UUID.randomUUID().toString();
                Instant now = Instant.now();
                String path = httpRequest.getRequestURI();

                User user = authService.register(request.getEmail(), request.getPassword());
                AuthResponse authResponse = new AuthResponse(user.getId(), user.getEmail());

                logger.info("Register success traceId={} email={} userId={}", traceId, user.getEmail(), user.getId());

                ApiResponse<AuthResponse> response = new ApiResponse<>(
                                SERVICE_NAME,
                                path,
                                traceId,
                                now,
                                authResponse);

                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .header("X-Trace-Id", traceId)
                                .body(response);
        }

        @PostMapping("/login")
        public ResponseEntity<ApiResponse<AuthResponse>> login(
                        @RequestBody @Valid LoginRequest request,
                        HttpServletRequest httpRequest) {
                String traceId = UUID.randomUUID().toString();
                Instant now = Instant.now();
                String path = httpRequest.getRequestURI();

                User user = authService.login(request.getEmail(), request.getPassword());
                AuthResponse authResponse = new AuthResponse(user.getId(), user.getEmail());

                logger.info("Login success traceId={} email={} userId={}", traceId, user.getEmail(), user.getId());

                ApiResponse<AuthResponse> response = new ApiResponse<>(
                                SERVICE_NAME,
                                path,
                                traceId,
                                now,
                                authResponse);

                return ResponseEntity.ok()
                                .header("X-Trace-Id", traceId)
                                .body(response);
        }

        @GetMapping("/validate")
        @PostMapping("/validate")
        public ResponseEntity<Void> validate(HttpServletRequest httpRequest) {
                String traceId = UUID.randomUUID().toString();
                String path = httpRequest.getRequestURI();
                String authorization = httpRequest.getHeader("Authorization");

                if (authorization == null || !authorization.startsWith("Bearer ")) {
                        logger.warn("Auth failed traceId={} path={} reason=missing_or_invalid_token", traceId, path);
                        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                        .header("X-Trace-Id", traceId)
                                        .build();
                }

                logger.info("Auth success traceId={} path={}", traceId, path);
                return ResponseEntity.ok()
                                .header("X-Trace-Id", traceId)
                                .build();
        }

        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<ErrorResponse> handleIllegalArgument(
                        IllegalArgumentException ex,
                        HttpServletRequest httpRequest) {
                String traceId = UUID.randomUUID().toString();
                Instant now = Instant.now();
                String path = httpRequest.getRequestURI();

                logger.warn("Business error traceId={} path={} message={}", traceId, path, ex.getMessage());

                ErrorResponse errorResponse = new ErrorResponse(
                                SERVICE_NAME,
                                path,
                                traceId,
                                now,
                                ex.getMessage());

                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
}
