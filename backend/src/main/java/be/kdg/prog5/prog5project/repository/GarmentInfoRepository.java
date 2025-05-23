package be.kdg.prog5.prog5project.repository;

import be.kdg.prog5.prog5project.domain.GarmentInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GarmentInfoRepository extends JpaRepository<GarmentInfo, Integer> {
}
