package be.kdg.prog5.prog5project.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "GARMENT")
public class Garment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GarmentID")
    private int id;

    @Column
    private String styleName;

    @Column
    private String colour;

    @Column
    private Size size;

    @ManyToOne(fetch=FetchType.LAZY, cascade=CascadeType.REMOVE)
    @JoinColumn( referencedColumnName = "ID", nullable = false)
    private GarmentInfo garmentInfo;

    @OneToMany(mappedBy = "garment", fetch=FetchType.LAZY)
    private List<Producer> producers = new ArrayList<>();

    public Garment() {
    }

    public Garment(String styleName, String colour, Size size) {
        this.styleName = styleName;
        this.colour = colour;
        this.size = size;
    }

    public Garment(String styleName, String colour, Size size, GarmentInfo garmentInfo) {
        this.styleName = styleName;
        this.colour = colour;
        this.size = size;
        this.garmentInfo = garmentInfo;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStyleName() {
        return styleName;
    }

    public String getColour() {
        return colour;
    }

    public Size getSize() {
        return size;
    }

    public void setStyleName(String styleName) {
        this.styleName = styleName;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public void addProducer(Producer producer) {
        this.producers.add(producer);
        producer.setGarment(this); // Ensure reverse association
    }

    public List<Producer> getProducers() {
        return producers;
    }

    public void setProducers(List<Producer> producers) {
        this.producers = producers;
    }

    public GarmentInfo getGarmentInfo() {
        return garmentInfo;
    }

    public void setGarmentInfo(GarmentInfo garmentInfo) {
        this.garmentInfo = garmentInfo;
    }


    public void setGarmentID(GarmentInfo garmentInfo) {
        this.garmentInfo = garmentInfo;
    }

    @Override
    public String toString() {
        return String.format("""
                Style: %s
                colour: %s
                Size: %s
                Garment ID: %d
                """,styleName,colour,size, garmentInfo.getId())
                + "Brands: ";
//                +  brands.stream()
//                .map(Brand::getBrandName)
//                .collect(Collectors.joining(", "))
//                + "\n";
    }
}
