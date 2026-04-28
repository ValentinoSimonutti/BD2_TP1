package unlp.info.bd2.model;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
@Entity
@DiscriminatorValue("DRIVER")
public class DriverUser extends User {

    private String expedient;

    public DriverUser() {
        super();
        this.routes = new ArrayList<Route>();
    }

    public DriverUser(String username, String password, String name, String email, Date birthdate, String phoneNumber, String expedient) {
        super(username, password, name, email, birthdate, phoneNumber);
        this.expedient = expedient;
        this.routes = new ArrayList<Route>();
    }

    @ManyToMany(mappedBy="driverList", fetch = FetchType.LAZY)
    private List<Route> routes;

    public String getExpedient() {
        return expedient;
    }

    public void setExpedient(String expedient) { this.expedient = expedient;}

    public List<Route> getRoutes() {
        return routes;
    }

    public void setRoutes(List<Route> routes) {
        this.routes = routes;
    }
}
