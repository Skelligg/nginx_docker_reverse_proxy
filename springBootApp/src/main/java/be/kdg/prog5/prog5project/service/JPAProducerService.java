package be.kdg.prog5.prog5project.service;

import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.domain.Garment;
import be.kdg.prog5.prog5project.domain.Producer;
import be.kdg.prog5.prog5project.repository.ProducerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;

@Service
public class JPAProducerService {
    private final ProducerRepository producerRepo;

    public JPAProducerService(ProducerRepository producerRepo) {
        this.producerRepo = producerRepo;
    }

    @Transactional
    public void createProducer(Garment garment, Brand brand, String factoryName, String location, LocalTime productionTime) {
        Producer producer = new Producer(factoryName, location, productionTime, garment, brand);
        producerRepo.save(producer);
    }

    @Transactional
    public void deleteProducersByGarmentId(int garmentId) {
        producerRepo.deleteByGarmentId(garmentId);
    }

    @Transactional
    public void deleteProducersByBrand(Brand brand) {
        producerRepo.deleteByBrand(brand);
    }
}
