package be.kdg.prog5.prog5project.repository;

import be.kdg.prog5.prog5project.domain.Garment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface GarmentRepository extends JpaRepository <Garment, Integer> {
    @Query("SELECT g FROM Garment g WHERE g.garmentInfo.productionDate = :productionDate OR g.garmentInfo.costOfProduction = :costOfProduction")
    List<Garment> findGarmentsByProductionDateAndCost(
            @Param("productionDate") LocalDate productionDate,
            @Param("costOfProduction") double costOfProduction);

    List<Garment> findAllByIdIn(List<Integer> ids);

    @Query("SELECT g from Garment g left join fetch g.garmentInfo gi left join fetch g.producers p left join fetch p.brand b where g.id = :id")
    Optional<Garment> findWithGarmentInfoAndBrands(int id);
}
