package cl.javadevs.springsecurityjwt.dtos;

public record UsuariosDTO (
        String dpi,
        String email,
        String lastname,
        String username,
        Long idUsuario,
        Long idQr,
        String qr,
        String role,
        String telefono
) {}
// Compare this snippet from src/main/java/com/umg/inteligencia_artificial/models/Roles.java:
// package com.umg.inteligencia_artificial.models;
//
