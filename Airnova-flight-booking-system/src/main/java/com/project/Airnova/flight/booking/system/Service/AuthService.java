package com.project.Airnova.flight.booking.system.Service;

import com.project.Airnova.flight.booking.system.dto.AuthResponse;
import com.project.Airnova.flight.booking.system.dto.LoginRequest;
import com.project.Airnova.flight.booking.system.dto.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest request);
    AuthResponse login(LoginRequest request);

}
