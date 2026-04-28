package unlp.info.bd2.repositories;

import unlp.info.bd2.model.Route;
import unlp.info.bd2.model.Stop;
import unlp.info.bd2.model.User;

import java.util.List;

public interface RouteRepository extends BaseRepository<Route,Long> {

    List<Route> findByPriceBelow(float price);

    List<Route> getRoutesWithStop(Stop stop);

    Long getMaxStopOfRoutes();

    List<Route> getRoutesNotSell();

    List<Route> getTop3RoutesWithMaxRating();

    boolean existsByTourGuide(User user);
}
