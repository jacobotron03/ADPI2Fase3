package ada.pi.fase3.services;

import ada.pi.fase3.EntityNotFoundException;
import ada.pi.fase3.models.dao.IReservaEntityDAO;
import ada.pi.fase3.models.entities.ReservaEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

@Service
@Transactional(readOnly = true)
public class ReservasService {

    private final IReservaEntityDAO reservaEntityDAO;

    public ReservasService(IReservaEntityDAO reservaEntityDAO) {
        this.reservaEntityDAO = reservaEntityDAO;
    }

    public List<ReservaEntity> findAll() {
        return (List<ReservaEntity>) reservaEntityDAO.findAll();
    }

    public ReservaEntity findById(int id) {
        return reservaEntityDAO.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    @Transactional
    public ReservaEntity save(ReservaEntity reservaEntity) {
        return reservaEntityDAO.save(reservaEntity);
    }

    @Transactional
    public void deleteById(int id) {
        if (reservaEntityDAO.existsById(id)) {
            reservaEntityDAO.deleteById(id);
        } else {
            throw new EntityNotFoundException();
        }
    }

    @Transactional
    public ReservaEntity update(ReservaEntity entity){
        return reservaEntityDAO.findById(entity.getId())
                .map(this.updateLogic(entity)).orElseThrow(EntityNotFoundException::new);
    }

    // FILTER
    private Predicate<ReservaEntity> hasTelefono(){
        return entity -> entity.getTelefono() != null;
    }

    // MAP
    private Function<ReservaEntity,ReservaEntity> updateLogic(ReservaEntity entity){
        return entityToUpdate -> {
            entityToUpdate.setTelefono(entity.getTelefono());
            entityToUpdate.setNombre(entity.getNombre());
            entityToUpdate.setHora(entity.getHora());
            entityToUpdate.setDia(entity.getDia());
            entityToUpdate.setDeporte(entity.getDeporte());
            return entityToUpdate;
        };
    }

    // FOR EACH
    private Consumer<ReservaEntity> printNames(){
        return entity -> System.out.println(entity.getNombre());
    }
}
