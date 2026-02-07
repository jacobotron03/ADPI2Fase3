package ada.pi.fase3.services;

import ada.pi.fase3.models.dao.IReservaEntityDAO;
import ada.pi.fase3.models.entities.ReservaEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservasService {

    private final IReservaEntityDAO reservaEntityDAO;

    public ReservasService(IReservaEntityDAO reservaEntityDAO) {
        this.reservaEntityDAO = reservaEntityDAO;
    }

    public List<ReservaEntity> findAllReservas() {
        return (List<ReservaEntity>) reservaEntityDAO.findAll();
    }

    public Optional<ReservaEntity> findReservaById(int id) {
        return reservaEntityDAO.findById(id);
    }

    public ReservaEntity saveReserva(ReservaEntity reservaEntity) {
        return reservaEntityDAO.save(reservaEntity);
    }

    public boolean existsReservaById(Integer id) {
        return reservaEntityDAO.existsById(id);
    }

    public void  deleteReservaById(int id) {
        reservaEntityDAO.deleteById(id);
    }
}
