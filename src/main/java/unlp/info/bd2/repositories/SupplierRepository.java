package unlp.info.bd2.repositories;

import unlp.info.bd2.model.Supplier;

import java.util.List;

/**
 * Repositorio para la entidad Supplier
 * Extiende BaseRepository para heredar operaciones CRUD
 */

public interface SupplierRepository extends BaseRepository <Supplier,Long> {

    // Métodos específicos de Supplier pueden ir aquí después
    // Por ahora, solo heredamos los básicos

    // Extiende BaseRepository para heredar los métodos genéricos
    // y especifica que T = Supplier, ID = Long
    Supplier findByAuthorizationNumber(String authorizationNumber);
    List<Supplier> getTopNSuppliersInPurchases(int n);
}
