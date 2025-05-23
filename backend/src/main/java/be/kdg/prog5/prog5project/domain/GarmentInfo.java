package be.kdg.prog5.prog5project.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "GARMENTINFO")
public class GarmentInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "ProdDate", nullable = false)
    private LocalDate productionDate;

    @Column(name = "ProdCost", nullable = false)
    private double costOfProduction;


    public GarmentInfo() {
    }

    public GarmentInfo(int id) {
        this.id = id;
    }

    public GarmentInfo(LocalDate productionDate, double costOfProduction) {
        this.productionDate = productionDate;
        this.costOfProduction = costOfProduction;
    }

    public int getId() {
        return id;
    }

    public LocalDate getProductionDate() {
        return productionDate;
    }

    public double getCostOfProduction() {
        return costOfProduction;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setProductionDate(LocalDate productionDate) {
        this.productionDate = productionDate;
    }

    public void setCostOfProduction(double costOfProduction) {
        this.costOfProduction = costOfProduction;
    }

    @Override
    public String toString() {
        return String.format("""
                ID: %d
                Date of Production: %s
                Cost of Production: %.2f
                """, id, productionDate, costOfProduction);
    }
}
