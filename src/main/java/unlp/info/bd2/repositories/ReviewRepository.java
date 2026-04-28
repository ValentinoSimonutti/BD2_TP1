package unlp.info.bd2.repositories;

import unlp.info.bd2.model.Review;

/**
 * Interfaz para el acceso a datos de las reseñas (Review).
 */
public interface ReviewRepository extends BaseRepository<Review, Long> {
    // Aquí irán consultas como getTourGuidesWithRating1 si decidís
    // hacerlas desde este repo en el punto 46.
}