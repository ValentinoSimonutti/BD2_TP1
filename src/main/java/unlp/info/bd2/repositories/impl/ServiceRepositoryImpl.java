package unlp.info.bd2.repositories.impl;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import unlp.info.bd2.model.Service;
import unlp.info.bd2.repositories.ServiceRepository;


public class ServiceRepositoryImpl extends BaseRepositoryImpl<Service, Long> implements ServiceRepository {

    public ServiceRepositoryImpl(SessionFactory sessionFactory) {
        // Vinculamos con la clase Service
        super(sessionFactory, Service.class);
    }
    
    @Override
    public unlp.info.bd2.model.Service findByNameAndSupplierId(String name, Long id) {
        return this.sessionFactory.getCurrentSession()
                .createQuery(
                        "from Service s where s.name = :name and s.supplier.id = :id",
                        unlp.info.bd2.model.Service.class
                )
                .setParameter("name", name)
                .setParameter("id", id)
                .uniqueResult();
    }

    @Override
    public unlp.info.bd2.model.Service getMostDemandedService() {
        // i. Servicio más solicitado (por cantidad sumada)
        return this.sessionFactory.getCurrentSession()
                .createQuery("select i.service from ItemService i group by i.service order by sum(i.quantity) desc", unlp.info.bd2.model.Service.class)
                .setMaxResults(1)
                .uniqueResult();
    }
}