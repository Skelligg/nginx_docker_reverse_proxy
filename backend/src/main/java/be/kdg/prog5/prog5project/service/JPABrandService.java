package be.kdg.prog5.prog5project.service;

import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.domain.Garment;
import be.kdg.prog5.prog5project.domain.Producer;
import be.kdg.prog5.prog5project.exceptions.EntityNotFoundException;
import be.kdg.prog5.prog5project.repository.BrandRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JPABrandService implements BrandService {
    private final BrandRepository brandRepo;
    private final JPAProducerService producerService;
    private final UserService userService;

    public JPABrandService(BrandRepository brandRepo, JPAProducerService producerService, UserService userService) {
        this.brandRepo = brandRepo;
        this.producerService = producerService;
        this.userService = userService;
    }

    @Override
    @Transactional
    public Optional<Brand> addBrand(String brandName, String coo, String ceo, long userId) {
        var brand = new Brand();
        brand.setBrandName(brandName);
        brand.setCountryOfOrigin(coo);
        brand.setCeo(ceo);
        brand.setUser(userService.findById(userId));
        return Optional.of(brandRepo.save(brand));
    }

    @Override
    public List<Brand> getAllBrandsByUserId(long userId) {
        return brandRepo.findAllByUserId(userId);
    }

    @Override
    public List<Brand> getBrandsByName(String brandName) {
        return brandRepo.findByBrandNameContainingIgnoreCase(brandName);
    }

    @Override
    public List<Brand> getAllBrands() {
        return brandRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Garment> getGarmentsByBrand(Brand brand) {
        return brand.getProducers().stream()
                .map(Producer::getGarment)
                .collect(Collectors.toList());
    }

    @Override
    public Brand getBrandById(int brandId) {
        return brandRepo.findWithGarmentAndUser(brandId)
                .orElseThrow(() -> new EntityNotFoundException("Brand not found with ID: " + brandId));
    }

    @Override
    @Transactional
    public void deleteBrand(int id) {
        Brand brand = brandRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Brand not found"));

        producerService.deleteProducersByBrand(brand);
        brandRepo.delete(brand);
    }

    @Override
    public List<Brand> getBrandsByCountryOfOrigin(String countryOfOrigin) {
        return brandRepo.findByCountryOfOriginContaining(countryOfOrigin);
    }

    @Override
    public List<Brand> findAllByIdIn(List<Integer> ids) {
        return brandRepo.findAllByIdIn(ids);
    }

    @Override
    public boolean updateCeo(int id, String ceo) {
        var brandOptional = brandRepo.findById(id);
        if(brandOptional.isEmpty()) {
            return false;
        }
        var brand = brandOptional.get();
        brand.setCeo(ceo);
        brandRepo.save(brand);
        return true;
    }
}
