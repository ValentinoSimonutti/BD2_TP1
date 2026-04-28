package unlp.info.bd2.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@DiscriminatorValue("GUIDE")
public class TourGuideUser extends User {

    private String education;

    public TourGuideUser() {
        super();
        this.routes = new ArrayList<Route>();
    }

    public TourGuideUser(String username, String password, String name, String email, Date birthdate, String phoneNumber,String education) {
        super(username, password, name, email, birthdate, phoneNumber);
        this.education = education;
        this.routes = new ArrayList<Route>();
    }

    @ManyToMany(mappedBy="tourGuideList",fetch = FetchType.LAZY)
    private List<Route> routes;
    
    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public void setRoutes(List<Route> routes) {
        this.routes = routes;
    }

}
