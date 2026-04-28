package unlp.info.bd2.repositories.impl;

import org.hibernate.SessionFactory;
import unlp.info.bd2.model.Purchase;
import unlp.info.bd2.model.Route;
import unlp.info.bd2.model.User;
import unlp.info.bd2.repositories.PurchaseRepository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * Implementación de Hibernate para el repositorio de Compras.
 * Utiliza el patrón Repository inyectando la SessionFactory
 */
public class PurchaseRepositoryImpl extends BaseRepositoryImpl<Purchase, Long> implements PurchaseRepository {

    public PurchaseRepositoryImpl(SessionFactory sessionFactory) {
        super(sessionFactory, Purchase.class);
    }

    @Override
    public List<Purchase> findByRoute(Route route) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("from Purchase p where p.route = :route", Purchase.class)
                .setParameter("route", route)
                .list();
    }

    @Override
    public Purchase findByCode(String code) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("from Purchase p where p.code= :code" , Purchase.class)
                .setParameter("code" , code)
                .uniqueResult();
    }

    @Override
    public List<Purchase> getAllPurchasesOfUsername(String username) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("from Purchase p where p.user.username = : username" , Purchase.class)
                .setParameter("username" ,username)
                .list();
    }

    public List<User> getUserSpendingMoreThan(Float mount) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("select distinct p.user from Purchase p " +
                        "where p.totalPrice >= :mount", User.class)
                .setParameter("mount", mount)
                .list();
    }

    public long getCountOfPurchasesBetweenDates(Date start, Date end) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("from Purchase p where p.date >= :start and p.date <= :end", Purchase.class)                .setParameter("start", start)
                .setParameter("end" , end)
                .list().size();
    }

    @Override
    public boolean existsByUserAndRouteAndDate(User user, Route route, Date date) {
        Long count = this.sessionFactory.getCurrentSession()
                .createQuery(
                        "select count(p) from Purchase p " +
                                "where p.user.id = :userId " +
                                "and p.route.id = :routeId " +
                                "and p.date = :date",
                        Long.class
                )
                .setParameter("userId", user.getId())
                .setParameter("routeId", route.getId())
                .setParameter("date", date)
                .getSingleResult();

        return count > 0;
    }

    @Override
    public boolean existsByCode(String code) {
        Long count = this.sessionFactory.getCurrentSession()
                .createQuery(
                        "select count(p) from Purchase p " +
                                "where p.code = :code",
                        Long.class
                )
                .setParameter("code", code)
                .getSingleResult();

        return count > 0;
    }

    @Override
    public Optional<Purchase> getPurchaseByCode(String code) {
        // Usamos uniqueResultOptional() que viene en Hibernate 6 para devolver el Optional directamente
        return this.sessionFactory.getCurrentSession()
                .createQuery("from Purchase p where p.code = :code", Purchase.class)
                .setParameter("code", code)
                .uniqueResultOptional();
    }

    @Override
    public long countByRoute(Route route) {
        // Realizamos un conteo de las compras que tienen asociada la ruta pasada por parámetro
        return (long) this.sessionFactory.getCurrentSession()
                .createQuery("select count(p) from Purchase p where p.route = :route")
                .setParameter("route", route)
                .uniqueResult();
    }

}