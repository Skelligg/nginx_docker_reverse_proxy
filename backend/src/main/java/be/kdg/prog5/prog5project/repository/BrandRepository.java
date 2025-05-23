package be.kdg.prog5.prog5project.repository;

import be.kdg.prog5.prog5project.domain.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository <Brand, Integer> {
    List<Brand> findByBrandNameContainingIgnoreCase(String brandName);

    List<Brand> findByCountryOfOriginContaining(String countryOfOrigin);

    List<Brand> findAllByIdIn(List<Integer> ids);

    @Query("SELECT b from Brand b left join fetch b.producers p left join fetch p.garment g left join fetch b.user where b.id = :id")
    Optional<Brand> findWithGarmentAndUser(int id);

    List<Brand> findAllByUserId(long userId);
}
