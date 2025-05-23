package be.kdg.prog5.prog5project.service;
import be.kdg.prog5.prog5project.TestHelper;
import be.kdg.prog5.prog5project.domain.Garment;
import be.kdg.prog5.prog5project.domain.Size;
import be.kdg.prog5.prog5project.repository.GarmentRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class GarmentServiceTest {
    @Autowired
    private GarmentService sut;
    @Autowired
    private TestHelper testHelper;
    @Autowired
    private GarmentRepository garmentRepository;

    @Test
    public void shouldReturnGarmentsMatchingProductionDateOnly() {
        // Arrange: Create garmentInfos with the same production date but different costs
        LocalDate productionDate = LocalDate.of(2023, 1, 1);
        var garmentInfo1 = testHelper.createGarmentInfo(productionDate, 20.0);
        var garmentInfo2 = testHelper.createGarmentInfo(productionDate, 25.0);
        var garmentInfo3 = testHelper.createGarmentInfo(productionDate, 30.0);

        testHelper.createGarment("Jacket", "Red", Size.M, garmentInfo1);
        testHelper.createGarment("Shirt", "Blue", Size.L, garmentInfo2);
        testHelper.createGarment("Pants", "Black", Size.S, garmentInfo3);

        // Act: Call the service method with only the production date
        List<Garment> garments = sut.getGarmentsByCriteria(productionDate, null);

        // Assert: Verify the correct garments are returned (matching production date)
        assertEquals(3, garments.size());
    }

    @Test
    public void shouldReturnGarmentsMatchingCostOnly() {
        // Arrange: Create garmentInfos with different costs
        LocalDate productionDate = LocalDate.of(2023, 1, 1);
        var garmentInfo1 = testHelper.createGarmentInfo(productionDate, 20.0);
        var garmentInfo2 = testHelper.createGarmentInfo(productionDate, 25.0);
        var garmentInfo3 = testHelper.createGarmentInfo(productionDate, 30.0);

        testHelper.createGarment("Jacket", "Red", Size.M, garmentInfo1);
        testHelper.createGarment("Shirt", "Blue", Size.L, garmentInfo2);
        testHelper.createGarment("Pants", "Black", Size.S, garmentInfo3);

        // Act: Call the service method with only the cost of production
        List<Garment> garments = sut.getGarmentsByCriteria(null, 25.0);

        // Assert: Verify the correct garment is returned (matching cost)
        assertEquals(1, garments.size());
    }

    @Test
    public void shouldReturnGarmentsMatchingBothDateAndCost() {
        // Arrange: Create garments with matching production date and cost of production, except 1
        LocalDate productionDate = LocalDate.of(2023, 1, 1);
        LocalDate productionDate2 = LocalDate.of(2023, 2, 1);

        var garmentInfo1 = testHelper.createGarmentInfo(productionDate, 25.0);
        var garmentInfo2 = testHelper.createGarmentInfo(productionDate, 25.0);
        var garmentInfo3 = testHelper.createGarmentInfo(productionDate, 30.0);
        var garmentInfo4 = testHelper.createGarmentInfo(productionDate2, 30.0);

        testHelper.createGarment("Jacket", "Red", Size.M, garmentInfo1);
        testHelper.createGarment("Shirt", "Blue", Size.L, garmentInfo2);
        testHelper.createGarment("Pants", "Black", Size.S, garmentInfo3);
        testHelper.createGarment("Pants", "Black", Size.S, garmentInfo4);

        // Act: Call the service method with both production date and cost
        List<Garment> garments = sut.getGarmentsByCriteria(productionDate, 25.0);

        // Assert: Verify the correct garments are returned (matching both criteria)
        assertEquals(3, garments.size());

    }

    @Test
    public void shouldReturnEmptyListWhenNoMatch() {
        // Arrange: No garments with the given date or cost
        LocalDate productionDate = LocalDate.of(2020, 1, 1); // Non-existing production date
        double costOfProduction = 9999.0; // Non-existing cost

        // Act: Call the service method with both criteria
        List<Garment> garments = sut.getGarmentsByCriteria(productionDate, costOfProduction);

        // Assert: Verify the result is empty (no match found)
        assertTrue(garments.isEmpty());
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}
