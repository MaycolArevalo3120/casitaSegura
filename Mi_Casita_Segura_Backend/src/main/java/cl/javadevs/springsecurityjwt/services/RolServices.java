package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.models.Roles;

import java.util.List;

public interface RolServices {
    public List<Roles> readAll();
}
