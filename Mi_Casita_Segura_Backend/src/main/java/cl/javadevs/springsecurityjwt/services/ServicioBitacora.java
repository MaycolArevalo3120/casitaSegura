package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.models.Bitacora;
import cl.javadevs.springsecurityjwt.repositories.BitacoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioBitacora {

    @Autowired
    private BitacoraRepository bitacoraRepository;

    public void guardar(Bitacora bitacora) {
        bitacoraRepository.save(bitacora);
    }
}


