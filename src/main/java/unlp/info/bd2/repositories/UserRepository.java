package unlp.info.bd2.repositories;

import unlp.info.bd2.model.TourGuideUser;
import unlp.info.bd2.model.User;

import java.util.List;

public interface UserRepository extends BaseRepository<User, Long> {

    User findByUsername(String username);


    List<TourGuideUser> getTourGuidesWithRating1();
}
