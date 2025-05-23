package be.kdg.prog5.prog5project.repository;

import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.domain.Garment;
import be.kdg.prog5.prog5project.domain.Producer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProducerRepository extends JpaRepository <Producer, Integer> {

    @Modifying
    @Query("DELETE FROM Producer p WHERE p.brand = :brand")
    void deleteByBrand(@Param("brand") Brand brand);

    @Query("SELECT p FROM Producer p JOIN FETCH p.brand WHERE p.garment = :garment")
    List<Producer> findByGarment(@Param("garment") Garment garment);

    @Modifying
    @Query("DELETE FROM Producer p WHERE p.garment.id = :garmentId")
    void deleteByGarmentId(@Param("garmentId") int garmentId);

    @Query("SELECT p FROM Producer p JOIN FETCH p.garment WHERE p.brand = :brand")
    List<Producer> findByBrand(@Param("brand") Brand brand);
}
