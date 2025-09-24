package br.com.minhaempresa.hotel.controller;

import br.com.minhaempresa.hotel.domain.Reserva;
import br.com.minhaempresa.hotel.services.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    @Autowired
    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    public ResponseEntity<Reserva> criarReserva(@RequestBody Reserva reserva) {
        Reserva novaReserva = reservaService.criarReserva(reserva);
        return ResponseEntity.created(URI.create("/reservas/" + novaReserva.getId())).body(novaReserva);
    }

    @GetMapping
    public ResponseEntity<List<Reserva>> buscarTodasAsReservas() {
        List<Reserva> reservas = reservaService.buscarTodasAsReservas();
        return ResponseEntity.ok(reservas);
    }
}