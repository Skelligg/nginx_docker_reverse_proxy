package be.kdg.prog5.prog5project;

import be.kdg.prog5.prog5project.domain.*;
import be.kdg.prog5.prog5project.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class TestHelper {
    @Autowired
    private BrandRepository brandRepository;
    @Autowired
    private GarmentRepository garmentRepository;
    @Autowired
    private ProducerRepository producerRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private GarmentInfoRepository garmentInfoRepository;

    public GarmentInfo createGarmentInfo(LocalDate productionDate, double costOfProduction) {
        var garmentInfo = new GarmentInfo(productionDate,costOfProduction);
        garmentInfoRepository.save(garmentInfo);
        return garmentInfo;
    }

    public Garment createGarment(String name, String colour, Size size, GarmentInfo garmentInfo) {
        var Garment = new Garment(name, colour, size, garmentInfo);
        garmentRepository.save(Garment);
        return Garment;
    }

    public Brand createBrand(String name, String countryOfOrigin, String ceo, User maintainer) {
        var brand = new Brand(name,countryOfOrigin,ceo, maintainer);
        brandRepository.save(brand);
        return brand;
    }

    public Producer createProducer(String name, String location, LocalTime time, Garment garment, Brand brand) {
        var producer = new Producer(name,location,time,garment,brand);
        producerRepository.save(producer);
        return producer;
    }

    public User createUser(String email, String password, Role role) {
        var user = new User(email, password, role);
        userRepository.save(user);
        return user;
    }

    public void cleanUp(){
        producerRepository.deleteAll();
        brandRepository.deleteAll();
        garmentRepository.deleteAll();
        garmentInfoRepository.deleteAll();
        userRepository.deleteAll();
    }
}
