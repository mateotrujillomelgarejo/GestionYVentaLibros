package com.Libreria.Spring_server.payload;

public record RegisterRequest(String username, String password, boolean admin) {}