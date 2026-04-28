package unlp.info.bd2.repositories.impl;

import org.hibernate.SessionFactory;
import unlp.info.bd2.model.TourGuideUser;
import unlp.info.bd2.model.User;
import unlp.info.bd2.repositories.UserRepository;

import java.util.List;

public class UserRepositoryImpl extends BaseRepositoryImpl<User, Long> implements UserRepository {

    public UserRepositoryImpl(SessionFactory sessionFactory) {
        super(sessionFactory, User.class);
    }

    @Override
    public User findByUsername(String username) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("from User u where u.username = :username", User.class)
                .setParameter("username", username)
                .uniqueResult();
    }

    @Override
    public List<TourGuideUser> getTourGuidesWithRating1() {
        // j. Guías asignados a tours con rating de 1 estrella [cite: 299, 300]
        return this.sessionFactory.getCurrentSession()
                .createQuery("select distinct tg from Purchase p join p.route.tourGuideList tg where p.review.rating = 1", TourGuideUser.class)
                .list();
    }

}
