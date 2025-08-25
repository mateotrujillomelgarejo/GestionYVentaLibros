package com.Libreria.Spring_server.payload;
import java.util.Set;

import com.Libreria.Spring_server.model.RoleName;

public record AuthResponse(String token, String username, Set<RoleName> roles) {}
