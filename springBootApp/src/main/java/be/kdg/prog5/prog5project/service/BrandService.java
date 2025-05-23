package be.kdg.prog5.prog5project.service;

import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.domain.Garment;

import java.util.List;
import java.util.Optional;

public interface BrandService {

    Optional<Brand> addBrand(String brandName, String coo, String ceo, long userId);

    List<Brand> getAllBrandsByUserId(long userId);

    List<Brand> getBrandsByName(String brandName);

    List<Brand> getAllBrands();

    List<Garment> getGarmentsByBrand(Brand brand);

    Brand getBrandById(int brandId);

    void deleteBrand(int id);

    List<Brand> getBrandsByCountryOfOrigin(String countryOfOrigin);

    List<Brand> findAllByIdIn(List<Integer> ids);

    boolean updateCeo(int id, String ceo);
}
