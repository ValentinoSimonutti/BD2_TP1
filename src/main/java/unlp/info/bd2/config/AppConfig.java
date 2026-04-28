package unlp.info.bd2.config;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import unlp.info.bd2.repositories.*;
import unlp.info.bd2.repositories.impl.*;
import unlp.info.bd2.services.*;

@Configuration
public class AppConfig {

    // --- REPOSITORIOS ---
    // Cada uno recibe el sessionFactory que viene de HibernateConfiguration

    @Bean
    public UserRepository userRepository(SessionFactory sessionFactory) {
        return new UserRepositoryImpl(sessionFactory);
    }

    @Bean
    public ItemServiceRepository itemServiceRepository(SessionFactory sessionFactory) {
        return new ItemServiceRepositoryImpl(sessionFactory);
    }

    @Bean
    public PurchaseRepository purchaseRepository(SessionFactory sessionFactory) {
        return new PurchaseRepositoryImpl(sessionFactory);
    }

    @Bean
    public ReviewRepository reviewRepository(SessionFactory sessionFactory) {
        return new ReviewRepositoryImpl(sessionFactory);
    }

    @Bean
    public RouteRepository routeRepository(SessionFactory sessionFactory) {
        return new RouteRepositoryImpl(sessionFactory);
    }

    @Bean
    public ServiceRepository serviceRepository(SessionFactory sessionFactory) {
        return new ServiceRepositoryImpl(sessionFactory);
    }

    @Bean
    public StopRepository stopRepository(SessionFactory sessionFactory) {
        return new StopRepositoryImpl(sessionFactory);
    }

    @Bean
    public SupplierRepository supplierRepository(SessionFactory sessionFactory) {
        return new SupplierRepositoryImpl(sessionFactory);
    }

    // --- SERVICIO ---
    // Le pasamos por parámetro todos los repositorios definidos arriba

    @Bean
    public ToursService toursService(UserRepository userRepository,
                                     ItemServiceRepository itemServiceRepository,
                                     PurchaseRepository purchaseRepository,
                                     ReviewRepository reviewRepository,
                                     RouteRepository routeRepository,
                                     ServiceRepository serviceRepository,
                                     StopRepository stopRepository,
                                     SupplierRepository supplierRepository) {
        return new ToursServiceImpl(
                supplierRepository,
                userRepository,
                routeRepository,
                reviewRepository,
                purchaseRepository,
                itemServiceRepository,
                serviceRepository,
                stopRepository
        );
    }
}