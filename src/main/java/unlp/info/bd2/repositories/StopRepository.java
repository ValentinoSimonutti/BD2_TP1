package unlp.info.bd2.repositories;

import unlp.info.bd2.model.Stop;
import java.util.List;

public interface StopRepository extends BaseRepository<Stop, Long> {

    List<Stop> findByNameStart(String name);
}