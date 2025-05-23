package be.kdg.prog5.prog5project.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "BRAND")
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BrandID")
    private int id;

    @Column( nullable = false, unique=true)
    private String brandName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private User user;

    @Column
    private String countryOfOrigin;

    @Column
    private String ceo;

    @OneToMany(mappedBy = "brand", fetch=FetchType.LAZY, orphanRemoval = true)
    private List<Producer> producers = new ArrayList<>();

    public Brand() {
    }

    public Brand(String brandName, String countryOfOrigin, String ceo, User user) {
        this.brandName = brandName;
        this.countryOfOrigin = countryOfOrigin;
        this.ceo = ceo;
        this.user=user;
    }


    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void addProducer(Producer producer) {
        this.producers.add(producer);
        producer.setBrand(this);
    }

    public String getCeo() {
        return ceo;
    }

    public String getCountryOfOrigin() {
        return countryOfOrigin;
    }

    public String getBrandName() {
        return brandName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public void setCountryOfOrigin(String countryOfOrigin) {
        this.countryOfOrigin = countryOfOrigin;
    }

    public void setCeo(String ceo) {
        this.ceo = ceo;
    }

    public List<Producer> getProducers() {
        return producers;
    }

    public void setProducers(List<Producer> producers) {
        this.producers = producers;
    }


    @Override
    public String toString() {
        return String.format("""
                Brand: %s
                Country of Origin: %s
                CEO: %s
                """,brandName,countryOfOrigin,ceo)
                + "Styles: ";
//                + garments.stream()
//                .map(Garment::getStyleName)
//                .collect(Collectors.joining(", "))
//                + "\n";
    }
}
