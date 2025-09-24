package br.com.minhaempresa.hotel.services;

import br.com.minhaempresa.hotel.domain.Reserva;
import br.com.minhaempresa.hotel.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;

    @Autowired
    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public Reserva criarReserva(Reserva reserva) {
        return reservaRepository.save(reserva);
    }

    public List<Reserva> buscarTodasAsReservas() {
        return reservaRepository.findAll();
    }

    public Optional<Reserva> buscarReservaPorId(Long id) {
        return reservaRepository.findById(id);
    }

    public Reserva atualizarReserva(Reserva reserva) {
        return reservaRepository.save(reserva);
    }

    public void deletarReserva(Long id) {
        reservaRepository.deleteById(id);
    }
}