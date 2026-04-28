package unlp.info.bd2.repositories;

import unlp.info.bd2.model.Purchase;
import unlp.info.bd2.model.Route;
import unlp.info.bd2.model.User;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Purchase.
 * Define el contrato para operaciones de persistencia de compras.
 */
public interface PurchaseRepository extends BaseRepository<Purchase, Long> {
    // Aquí se agregarán las consultas HQL del punto 46 más adelante

    List<Purchase> findByRoute(Route route);
    Purchase findByCode(String code);

    List<Purchase> getAllPurchasesOfUsername(String username);

    List <User> getUserSpendingMoreThan(Float mount);

    long getCountOfPurchasesBetweenDates(Date start, Date end);

    boolean existsByUserAndRouteAndDate(User user, Route route, Date date);

    boolean existsByCode(String code);

    Optional<Purchase> getPurchaseByCode(String code);

    long countByRoute(Route route);
}