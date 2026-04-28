package unlp.info.bd2.repositories;

import unlp.info.bd2.model.Service;
import java.util.Optional;

/**
 * Repositorio para la entidad Service.
 */
public interface ServiceRepository extends BaseRepository<Service, Long> {

    unlp.info.bd2.model.Service findByNameAndSupplierId(String name, Long supplierId);

    Service getMostDemandedService();
}