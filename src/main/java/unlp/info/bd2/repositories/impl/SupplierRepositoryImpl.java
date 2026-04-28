package unlp.info.bd2.repositories.impl;

import org.hibernate.SessionFactory;
import unlp.info.bd2.model.Supplier;
import unlp.info.bd2.repositories.SupplierRepository;

import java.util.List;
public class SupplierRepositoryImpl extends BaseRepositoryImpl<Supplier, Long> implements SupplierRepository {

    public SupplierRepositoryImpl(SessionFactory sessionFactory) {
        // Llamamos al constructor de BaseRepositoryImpl
        // Le pasamos la fábrica y le decimos: "Tus entidades son Supplier.class"
        super(sessionFactory, Supplier.class);
    }

    @Override
    public Supplier findByAuthorizationNumber(String authorizationNumber) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("from Supplier s where s.authorizationNumber = :auth", Supplier.class)
                .setParameter("auth", authorizationNumber)
                .uniqueResult();
    }

    @Override
    public List<Supplier> getTopNSuppliersInPurchases(int n) {
        // c. Top N proveedores con más apariciones en compras [cite: 285, 286]
        return this.sessionFactory.getCurrentSession()
                .createQuery("select i.service.supplier from ItemService i group by i.service.supplier order by count(i) desc", Supplier.class)
                .setMaxResults(n)
                .list();
    }

    // hereda save, findById, findAll y delete.
}