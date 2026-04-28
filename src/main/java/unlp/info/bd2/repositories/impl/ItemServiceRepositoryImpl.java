package unlp.info.bd2.repositories.impl;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import unlp.info.bd2.model.ItemService;
import unlp.info.bd2.repositories.ItemServiceRepository;

public class ItemServiceRepositoryImpl extends BaseRepositoryImpl<ItemService, Long> implements ItemServiceRepository {

    public ItemServiceRepositoryImpl(SessionFactory sessionFactory) {
        super(sessionFactory, ItemService.class);
    }
}
