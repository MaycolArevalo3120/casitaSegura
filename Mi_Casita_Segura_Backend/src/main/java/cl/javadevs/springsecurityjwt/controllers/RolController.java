package cl.javadevs.springsecurityjwt.controllers;

import cl.javadevs.springsecurityjwt.models.Roles;
import cl.javadevs.springsecurityjwt.services.RolServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rol/")
public class RolController {
    private final RolServices rolServices;

    @Autowired
    public RolController(RolServices rolServices) {
        this.rolServices = rolServices;
    }

    @GetMapping(value = "listar", headers = "Accept=application/json")
    public List<Roles> listarCelulares() {
        return rolServices.readAll();
    }
}
