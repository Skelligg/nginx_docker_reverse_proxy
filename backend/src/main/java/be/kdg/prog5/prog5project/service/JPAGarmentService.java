package be.kdg.prog5.prog5project.service;

import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.domain.Garment;
import be.kdg.prog5.prog5project.domain.GarmentInfo;
import be.kdg.prog5.prog5project.domain.Producer;
import be.kdg.prog5.prog5project.exceptions.EntityNotFoundException;
import be.kdg.prog5.prog5project.repository.GarmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JPAGarmentService implements GarmentService {
    private final GarmentRepository garmentRepo;
    private final JPAProducerService producerService; // Injected ProducerService

    public JPAGarmentService(GarmentRepository garmentRepo, JPAProducerService producerService) {
        this.garmentRepo = garmentRepo;
        this.producerService = producerService;
    }

    @Override
    @Transactional
    public void addGarment(Garment garment, GarmentInfo garmentInfo, List<Brand> brands) {
        garment.setGarmentID(garmentInfo);
        garmentRepo.save(garment);

        for (Brand brand : brands) {
            producerService.createProducer(garment, brand, "Default Factory", "Unknown", LocalTime.now());
        }
    }

    @Override
    public List<Garment> getAllGarments() {
        return garmentRepo.findAll();
    }

    @Override
    public List<Garment> getGarmentsByCriteria(LocalDate productionDate, Double costOfProduction) {
        if (costOfProduction == null) {
            costOfProduction = 0.0;
        }
        return garmentRepo.findGarmentsByProductionDateAndCost(productionDate, costOfProduction);
    }

    @Override
    public Garment findGarmentById(int id) {
        return garmentRepo.findWithGarmentInfoAndBrands(id)
                .orElseThrow(() -> new EntityNotFoundException("Garment not found with ID: " + id));
    }

    @Override
    public List<Brand> getBrandsByGarment(Garment garment) {
        return garment.getProducers().stream()
                .map(Producer::getBrand)
                .collect(Collectors.toList());
    }


    @Override
    @Transactional
    public void deleteGarment(int id) {
        if (garmentRepo.existsById(id)) {
            producerService.deleteProducersByGarmentId(id);
            garmentRepo.deleteById(id);
        }
    }

    @Override
    public List<Garment> findAllByIdIn(List<Integer> ids) {
        return garmentRepo.findAllByIdIn(ids);
    }
}
