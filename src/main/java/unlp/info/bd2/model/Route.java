package unlp.info.bd2.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import org.springframework.beans.MutablePropertyValues;

@Entity
public class Route {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private float price;

    private float totalKm;

    private int maxNumberUsers;

    @ManyToMany
    @JoinTable(
            name = "route_stop",
            joinColumns = @JoinColumn(name = "route_id"),
            inverseJoinColumns = @JoinColumn(name = "stop_id")
    )
    private List<Stop> stops;

    @ManyToMany
    @JoinTable(
            name="route_driver",
            joinColumns=@JoinColumn(name="route_id"),
            inverseJoinColumns=@JoinColumn(name="driver_id")
    )
    private List<DriverUser> driverList;

    @ManyToMany
    @JoinTable(
            name="route_guide",
            joinColumns=@JoinColumn(name="route_id"),
            inverseJoinColumns=@JoinColumn(name="guide_id")
    )
    private List<TourGuideUser> tourGuideList;

    public Route() {
        this.stops = new ArrayList<>();
        this.driverList = new ArrayList<>();
        this.tourGuideList = new ArrayList<>();
    }

    public Route(String name, float price, float totalKm, int maxNumberUsers) {
        this();
        this.name = name;
        this.price = price;
        this.totalKm = totalKm;
        this.maxNumberUsers = maxNumberUsers;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public float getTotalKm() {
        return totalKm;
    }

    public void setTotalKm(float totalKm) {
        this.totalKm = totalKm;
    }

    public int getMaxNumberUsers() {
        return maxNumberUsers;
    }

    public void setMaxNumberUsers(int maxNumberUsers) {
        this.maxNumberUsers = maxNumberUsers;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    public List<DriverUser> getDriverList() {
        return driverList;
    }

    public void setDriverList(List<DriverUser> driverList) {
        this.driverList = driverList;
    }

    public List<TourGuideUser> getTourGuideList() {
        return tourGuideList;
    }

    public void setTourGuideList(List<TourGuideUser> tourGuideList) {
        this.tourGuideList = tourGuideList;
    }

    public void addDriver(DriverUser driverUser){
        this.driverList.add(driverUser);
    }

    public void addTourGuide(TourGuideUser tourGuideUser){
        this.tourGuideList.add(tourGuideUser);
    }

}
