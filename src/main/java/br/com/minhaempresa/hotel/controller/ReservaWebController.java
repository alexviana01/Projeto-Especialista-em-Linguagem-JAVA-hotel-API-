package br.com.minhaempresa.hotel.controller;

import br.com.minhaempresa.hotel.domain.Reserva;
import br.com.minhaempresa.hotel.services.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web/reservas")
public class ReservaWebController {

    private final ReservaService reservaService;

    @Autowired
    public ReservaWebController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public String listarReservas(Model model) {
        model.addAttribute("reservas", reservaService.buscarTodasAsReservas());
        return "reservas";
    }

    @GetMapping("/novo")
    public String mostrarFormularioDeNovaReserva(Model model) {
        model.addAttribute("reserva", new Reserva());
        return "reserva-form";
    }

    @PostMapping
    public String salvarReserva(@ModelAttribute("reserva") Reserva reserva) {
        reservaService.criarReserva(reserva);
        return "redirect:/web/reservas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioDeEdicao(@PathVariable Long id, Model model) {
        Reserva reserva = reservaService.buscarReservaPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva inválida:" + id));
        model.addAttribute("reserva", reserva);
        return "reserva-form";
    }

    @GetMapping("/deletar/{id}")
    public String deletarReserva(@PathVariable Long id) {
        reservaService.deletarReserva(id);
        return "redirect:/web/reservas";
    }
}