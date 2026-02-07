package ada.pi.fase3.models.dao;

import ada.pi.fase3.models.entities.ReservaEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IReservaEntityDAO extends CrudRepository<ReservaEntity, Integer> {
}
