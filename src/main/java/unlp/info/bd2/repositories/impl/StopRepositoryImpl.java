package unlp.info.bd2.repositories.impl;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import unlp.info.bd2.model.Stop;
import unlp.info.bd2.repositories.StopRepository;

import java.util.List;

public class StopRepositoryImpl extends BaseRepositoryImpl<Stop, Long> implements StopRepository {

    public StopRepositoryImpl(SessionFactory sessionFactory) {
        super(sessionFactory, Stop.class);
    }
    @Override
    public List<Stop> findByNameStart(String name) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("from Stop s where s.name like :name", Stop.class)
                .setParameter("name", name + "%")
                .list();
    }
}