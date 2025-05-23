package be.kdg.prog5.prog5project.service;

import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.domain.Garment;
import be.kdg.prog5.prog5project.domain.GarmentInfo;

import java.time.LocalDate;
import java.util.List;

public interface GarmentService {

    void addGarment(Garment garment, GarmentInfo garmentInfo, List<Brand> brands);

    List<Garment> getAllGarments();

    List<Garment> getGarmentsByCriteria(LocalDate productionDate, Double costOfProduction);

    Garment findGarmentById(int id);

    List<Brand> getBrandsByGarment(Garment garment);

    void deleteGarment(int id);

    List<Garment> findAllByIdIn(List<Integer> ids);
}
