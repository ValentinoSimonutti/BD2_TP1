package unlp.info.bd2.services;

import org.springframework.transaction.annotation.Transactional;
import unlp.info.bd2.model.*;
import unlp.info.bd2.repositories.*;
import unlp.info.bd2.utils.ToursException;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Transactional
public class ToursServiceImpl implements ToursService {

    private final SupplierRepository supplierRepository;
    private final UserRepository userRepository;
    private final RouteRepository routeRepository;
    private final ReviewRepository reviewRepository;
    private final PurchaseRepository purchaseRepository;
    private final ItemServiceRepository itemServiceRepository;
    private final ServiceRepository serviceRepository;
    private final StopRepository stopRepository;

    // Inyección por constructor (Spring la detecta automáticamente)
    public ToursServiceImpl(SupplierRepository supplierRepository ,  UserRepository userRepository, RouteRepository routeRepository ,
                            ReviewRepository reviewRepository , PurchaseRepository purchaseRepository ,
                            ItemServiceRepository itemServiceRepository, ServiceRepository serviceRepository,
                            StopRepository stopRepository) {

        this.supplierRepository = supplierRepository;
        this.userRepository = userRepository;
        this.routeRepository = routeRepository;
        this.reviewRepository = reviewRepository;
        this.purchaseRepository = purchaseRepository;
        this.itemServiceRepository = itemServiceRepository;
        this.serviceRepository = serviceRepository;
        this.stopRepository = stopRepository;
    }

    @Override
    public User createUser(String username, String password, String name, String email, Date birthdate, String phoneNumber) throws ToursException {
        try {
            User u = new User(username, password, name, email, birthdate, phoneNumber);
            this.userRepository.save(u);
            return u;
        }
        catch (Exception e) {
            String response = "El username ya existe" + e.getMessage();
            throw new ToursException(e.getMessage());
        }
    }

    @Override
    public DriverUser createDriverUser(String username, String password, String fullName, String email, Date birthdate, String phoneNumber, String expedient) throws ToursException {
        DriverUser d = new DriverUser(username,password,fullName,email,birthdate,phoneNumber,expedient);
        this.userRepository.save(d);
        return d;
    }

    @Override
    public TourGuideUser createTourGuideUser(String username, String password, String fullName, String email, Date birthdate, String phoneNumber, String education) throws ToursException {
        TourGuideUser t = new TourGuideUser(username,password,fullName,email,birthdate,phoneNumber,education);
        this.userRepository.save(t);
        return t;
    }

    @Override
    public Optional<User> getUserById(Long id) throws ToursException {
        return Optional.ofNullable(this.userRepository.findById(id));
    }

    @Override
    public Optional<User> getUserByUsername(String username) throws ToursException {
        return Optional.ofNullable(this.userRepository.findByUsername(username));
    }

    @Override
    public User updateUser(User user) throws ToursException {
         this.userRepository.save(user);
         return user;
    }

    @Override
    public void deleteUser(User user) throws ToursException {

        if (!user.isActive()) {
            throw new ToursException("El usuario se encuentra desactivado");
        }

        //  validar si es guía
        boolean hasRoutes = this.routeRepository.existsByTourGuide(user);
        if (hasRoutes) {
            throw new ToursException("El usuario no puede ser desactivado");
        }

        //  tiene compras →  borrado logico
        if (!user.getPurchaseList().isEmpty()) {
            user.setActive(false);
            this.userRepository.save(user);
            return;
        }

        //  borrado físico
        this.userRepository.delete(user);
    }

    @Override
    public Stop createStop(String name, String description) throws ToursException {
        Stop s = new Stop(name,description);
        this.stopRepository.save(s);
        return s;
    }

    @Override
    public List<Stop> getStopByNameStart(String name) {
        return this.stopRepository.findByNameStart(name);
    }

    @Override
    public Route createRoute(String name, float price, float totalKm, int maxNumberOfUsers, List<Stop> stops) throws ToursException {
        Route r = new Route(name,price,totalKm,maxNumberOfUsers);
        r.setStops(stops);
        this.routeRepository.save(r);
        return r;
    }

    @Override
    public Optional<Route> getRouteById(Long id) {
        return Optional.ofNullable(this.routeRepository.findById(id));
    }

    @Override
    public List<Route> getRoutesBelowPrice(float price) {
        return this.routeRepository.findByPriceBelow(price);
    }

    @Override
    public void assignDriverByUsername(String username, Long idRoute) throws ToursException {

        User user = this.userRepository.findByUsername(username);
        Route route = this.routeRepository.findById(idRoute);

        if (user == null || route == null || !(user instanceof DriverUser)) {
            throw new ToursException("No pudo realizarse la asignación");
        }

        route.getDriverList().add((DriverUser) user);
        this.routeRepository.save(route);
    }

    @Override
    public void assignTourGuideByUsername(String username, Long idRoute) throws ToursException {

        User user = this.userRepository.findByUsername(username);
        Route route = this.routeRepository.findById(idRoute);

        if (user == null || route == null || !(user instanceof TourGuideUser)) {
            throw new ToursException("No pudo realizarse la asignación");
        }

        route.getTourGuideList().add((TourGuideUser) user);
        this.routeRepository.save(route);
    }

    @Override
    public Supplier createSupplier(String businessName, String authorizationNumber) throws ToursException {
        try {
            Supplier s = new Supplier(businessName, authorizationNumber);
            this.supplierRepository.save(s);
            return s;
        } catch (Exception e) {
            throw new ToursException("Supplier duplicado");
        }
    }
    @Override
    public unlp.info.bd2.model.Service addServiceToSupplier(String name, float price, String description, Supplier supplier) throws ToursException {
        unlp.info.bd2.model.Service s = new unlp.info.bd2.model.Service(name, price, description);
        s.setSupplier(supplier);
        supplier.getServices().add(s);
        this.serviceRepository.save(s);
        return s;// ¡No te olvides de persistir!
    }

    @Override
    public unlp.info.bd2.model.Service updateServicePriceById(Long id, float newPrice) throws ToursException {
        // 1. Buscamos el servicio (asumiendo que devuelve el objeto o null)
        unlp.info.bd2.model.Service s = this.serviceRepository.findById(id);

        // 2. Verificamos si existe
        if (s == null) {
            throw new ToursException("Service not found");
        }

        // 3. Modificamos y guardamos
        s.setPrice(newPrice);
        this.serviceRepository.save(s);
        return s;
    }

    @Override
    public Optional<Supplier> getSupplierById(Long id) {
        return Optional.ofNullable(this.supplierRepository.findById(id));
    }

    @Override
    public Optional<Supplier> getSupplierByAuthorizationNumber(String authorizationNumber) {
        return Optional.ofNullable(this.supplierRepository.findByAuthorizationNumber(authorizationNumber));
    }

    @Override
    public Optional<unlp.info.bd2.model.Service> getServiceByNameAndSupplierId(String name, Long id) throws ToursException {
        return Optional.ofNullable(this.serviceRepository.findByNameAndSupplierId(name, id));
    }

    @Override
    public Purchase createPurchase(String code, Date date, Route route, User user) throws ToursException {
        // 1. Validar código único (Mensaje exacto para el assert)
        if (this.purchaseRepository.getPurchaseByCode(code).isPresent()) {
            throw new ToursException("Constraint Violation");
        }

        // 2. Validar capacidad de la ruta preguntando al Repositorio
        // Como la Ruta no tiene la lista, contamos cuántas compras tienen asignada esta ruta
        long ocupacionActual = this.purchaseRepository.countByRoute(route);
        if (ocupacionActual >= route.getMaxNumberUsers()) {
            throw new ToursException("No puede realizarse la compra");
        }

        // 3. Crear y persistir
        Purchase p = new Purchase(code, date, route, user);
        p.setTotalPrice(route.getPrice()); // La compra arranca con el precio de la ruta

        // Relación con el usuario (esta sí es bidireccional según tu código)
        user.getPurchaseList().add(p);

        this.purchaseRepository.save(p);
        return p;
    }

    @Override
    public Purchase createPurchase(String code, Route route, User user) throws ToursException {
        // 1. Validar código único
        if (this.purchaseRepository.getPurchaseByCode(code).isPresent()) {
            throw new ToursException("Constraint Violation");
        }

        // 2. Validar capacidad
        if (this.purchaseRepository.countByRoute(route) >= route.getMaxNumberUsers()) {
            throw new ToursException("No puede realizarse la compra");
        }

        // 3. Crear (usando el constructor que setea la fecha actual)
        Purchase p = new Purchase(code, route, user);
        p.setTotalPrice(route.getPrice());

        user.getPurchaseList().add(p);

        this.purchaseRepository.save(p);
        return p;
    }

    @Override
    public ItemService addItemToPurchase(Service service, int quantity, Purchase purchase) throws ToursException {

        ItemService item = new ItemService(quantity, service);

        // relaciones
        item.setPurchase(purchase);
        purchase.getItemServiceList().add(item);
        service.getItemServiceList().add(item);

        // lógica
        float extraPrice = service.getPrice() * quantity;
        purchase.setTotalPrice(purchase.getTotalPrice() + extraPrice);

        this.itemServiceRepository.save(item);
        this.purchaseRepository.save(purchase);

        return item;
    }

    @Override
    public Optional<Purchase> getPurchaseByCode(String code) {
        return Optional.ofNullable(this.purchaseRepository.findByCode(code));
    }

    @Override
    public void deletePurchase(Purchase purchase) throws ToursException {

        // 1. sacar la purchase del user
        User user = purchase.getUser();
        if (user != null) {
            user.getPurchaseList().remove(purchase);
        }

        // 2. limpiar items
        for (ItemService item : purchase.getItemServiceList()) {

            // romper relación con service
            Service service = item.getService();
            if (service != null) {
                service.getItemServiceList().remove(item);
            }

            // romper relación con purchase
            item.setPurchase(null);
        }

        // 3. limpiar lista
        purchase.getItemServiceList().clear();

        // 4. borrar purchase
        this.purchaseRepository.delete(purchase);
    }

    @Override
    public Review addReviewToPurchase(int rating, String comment, Purchase purchase) throws ToursException {
        Review r = new Review(rating, comment);
        r.setPurchase(purchase);
        purchase.setReview(r); // Sincronizamos ambos lados
        this.reviewRepository.save(r);
        return r;
    }

    @Override
    public void deleteRoute(Route route) throws ToursException {
        // CORRECCIÓN: Debemos pedirle al repo que busque compras ASOCIADAS a esa ruta
        // Para esto, vas a necesitar agregar el método findByRoute en tu PurchaseRepository
        List<Purchase> purchases = this.purchaseRepository.findByRoute(route);

        if (!purchases.isEmpty()) {
            throw new ToursException("No se puede eliminar la ruta: posee compras asociadas.");
        }

        this.routeRepository.delete(route);
    }

    @Override
    public List<Purchase> getAllPurchasesOfUsername(String username) {
        return this.purchaseRepository.getAllPurchasesOfUsername(username);
    }

    @Override
    public List<User> getUserSpendingMoreThan(float mount) {
        return this.purchaseRepository.getUserSpendingMoreThan(mount);
    }

    @Override
    public List<Supplier> getTopNSuppliersInPurchases(int n) {
        return this.supplierRepository.getTopNSuppliersInPurchases(n);
    }

    @Override
    public long getCountOfPurchasesBetweenDates(Date start, Date end) {
        return this.purchaseRepository.getCountOfPurchasesBetweenDates(start,end);
    }

    @Override
    public List<Route> getRoutesWithStop(Stop stop) {
        return this.routeRepository.getRoutesWithStop(stop);
    }

    @Override
    public Long getMaxStopOfRoutes() {
        return this.routeRepository.getMaxStopOfRoutes();
    }

    @Override
    public List<Route> getRoutsNotSell() {
        return this.routeRepository.getRoutesNotSell();
    }

    @Override
    public List<Route> getTop3RoutesWithMaxRating() {
        return this.routeRepository.getTop3RoutesWithMaxRating();
    }

    @Override
    public unlp.info.bd2.model.Service getMostDemandedService() {
        return this.serviceRepository.getMostDemandedService();
    }

    @Override
    public List<TourGuideUser> getTourGuidesWithRating1() {
        return this.userRepository.getTourGuidesWithRating1();
    }
}




