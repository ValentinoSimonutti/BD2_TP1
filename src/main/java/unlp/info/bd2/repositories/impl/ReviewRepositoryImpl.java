package unlp.info.bd2.repositories.impl;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import unlp.info.bd2.model.Review;
import unlp.info.bd2.repositories.ReviewRepository;

public class ReviewRepositoryImpl extends BaseRepositoryImpl<Review, Long> implements ReviewRepository {

    public ReviewRepositoryImpl(SessionFactory sessionFactory) {
        // Vinculamos este repositorio con la clase Review
        super(sessionFactory, Review.class);
    }
}