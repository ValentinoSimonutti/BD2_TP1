package unlp.info.bd2.repositories.impl;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import unlp.info.bd2.model.Route;
import unlp.info.bd2.model.Stop;
import unlp.info.bd2.model.User;
import unlp.info.bd2.repositories.RouteRepository;

import java.util.List;

public class RouteRepositoryImpl extends BaseRepositoryImpl<Route,Long> implements RouteRepository {

    public RouteRepositoryImpl(SessionFactory s){
        super(s , Route.class);
    }

    @Override
    public List<Route> findByPriceBelow(float price) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("from Route r where r.price < :price", Route.class)
                .setParameter("price", price)
                .list();
    }

    public List<Route> getRoutesWithStop(Stop stop) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("from Route r join r.stops s where s = :stop" , Route.class )
                .setParameter("stop",stop)
                .list();
    }
    @Override
    public Long getMaxStopOfRoutes() {
        // f. Cantidad máxima de paradas en un recorrido [cite: 291, 292]
        return (Long) this.sessionFactory.getCurrentSession()
                .createQuery("select cast(max(size(r.stops)) as long) from Route r")
                .uniqueResult();
    }

    @Override
    public List<Route> getRoutesNotSell() {
        // g. Recorridos que nunca fueron vendidos [cite: 293, 294]
        return this.sessionFactory.getCurrentSession()
                .createQuery("select r from Route r where r not in (select p.route from Purchase p)", Route.class)
                .list();
    }

    @Override
    public List<Route> getTop3RoutesWithMaxRating() {
        // h. Top 3 rutas con mejor promedio de rating [cite: 295, 296]
        return this.sessionFactory.getCurrentSession()
                .createQuery("select p.route from Purchase p group by p.route order by avg(p.review.rating) desc", Route.class)
                .setMaxResults(3)
                .list();
    }

    @Override
    public boolean existsByTourGuide(User user) {
        Long count = this.sessionFactory.getCurrentSession()
                .createQuery(
                        "select count(r) from Route r " +
                                "join r.tourGuideList tg " +
                                "where tg.id = :guideId",
                        Long.class
                )
                .setParameter("guideId", user.getId())
                .getSingleResult();

        return count > 0;
    }
}
