package ada.pi.fase3.controllers;

import ada.pi.fase3.models.entities.ReservaEntity;
import ada.pi.fase3.services.ReservasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reservas")
public class ReservasController {

    private final ReservasService reservaService;

    public ReservasController(ReservasService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public List<ReservaEntity> findAll() {
        return reservaService.findAllReservas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaEntity> findById(@PathVariable Integer id) {
        Optional<ReservaEntity> reservaOpt = reservaService.findReservaById(id);
        return reservaOpt.map(reservaEntity -> ResponseEntity.ok().body(reservaEntity)).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ReservaEntity saveReserva(@RequestBody ReservaEntity reservaEntity) {
        return reservaService.saveReserva(reservaEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateReserva(@PathVariable Integer id, @RequestBody ReservaEntity reservaEntity) {
        Optional<ReservaEntity> reservaOpt = reservaService.findReservaById(id);
        if (reservaOpt.isPresent()) {
            reservaEntity.setId(id);
            reservaService.saveReserva(reservaEntity);
            return ResponseEntity.ok().body("Reserva actualizada correctamente.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReserva(@PathVariable Integer id) {
        if(reservaService.existsReservaById(id)) {
            reservaService.deleteReservaById(id);
            return ResponseEntity.ok().body("Reserva borrada correctamente.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
