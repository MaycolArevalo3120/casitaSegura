package cl.javadevs.springsecurityjwt.services;

import cl.javadevs.springsecurityjwt.models.Reservacion;
import cl.javadevs.springsecurityjwt.repositories.ReservacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservacionService {

    @Autowired
    private ReservacionRepository reservacionRepository;

    public Reservacion crearReservacion(Reservacion reservacion) {
        return reservacionRepository.save(reservacion);
    }

    public void eliminarReservacion(Long id) {
        reservacionRepository.deleteById(id);
    }

    public List<Reservacion> listarReservaciones() {
        return reservacionRepository.findAll();
    }

    public Optional<Reservacion> buscarPorId(Long id) {
        return reservacionRepository.findById(id);
    }
}

