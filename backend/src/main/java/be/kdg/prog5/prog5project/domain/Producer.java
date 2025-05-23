package be.kdg.prog5.prog5project.domain;

import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@Table(name = "PRODUCER")
public class Producer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false)
    private String factoryName;
    @Column(nullable = false)
    private String location;
    @Column(nullable = false)
    private LocalTime productionTime;
    @ManyToOne(fetch=FetchType.LAZY, optional = false)
    @JoinColumn(name = "garment_id")
    private Garment garment;
    @ManyToOne(fetch=FetchType.LAZY, optional = false)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    public Producer() {}

    public Producer(String factoryName, String location, LocalTime productionTime, Garment garment, Brand brand) {
        this.factoryName = factoryName;
        this.location = location;
        this.productionTime = productionTime;
        this.garment = garment;
        this.brand = brand;
    }

    public LocalTime getProductionTime() {
        return productionTime;
    }

    public void setProductionTime(LocalTime productionTime) {
        this.productionTime = productionTime;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public Garment getGarment() {
        return garment;
    }

    public void setGarment(Garment garment) {
        this.garment = garment;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getFactoryName() {
        return factoryName;
    }

    public void setFactoryName(String factoryName) {
        this.factoryName = factoryName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
