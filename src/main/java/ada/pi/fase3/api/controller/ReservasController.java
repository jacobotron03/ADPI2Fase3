package ada.pi.fase3.api.controller;

import ada.pi.fase3.models.entities.ReservaEntity;
import ada.pi.fase3.services.ReservasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservasController {

    private final ReservasService reservaService;

    public ReservasController(ReservasService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public ResponseEntity<List<ReservaEntity>> findAll() {
        return ResponseEntity.ok(reservaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaEntity> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(reservaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ReservaEntity> saveReserva(@RequestBody ReservaEntity reservaEntity) {
        return ResponseEntity.ok(reservaService.save(reservaEntity));
    }

    @PutMapping
    public ResponseEntity<ReservaEntity> updateReserva(@RequestBody ReservaEntity entity) {
        return ResponseEntity.ok(reservaService.update(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReserva(@PathVariable Integer id) {
        reservaService.deleteById(id);
        return ResponseEntity.ok(null);
    }
}
