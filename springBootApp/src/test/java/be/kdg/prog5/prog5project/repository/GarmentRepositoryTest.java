package be.kdg.prog5.prog5project.repository;

import be.kdg.prog5.prog5project.TestHelper;
import be.kdg.prog5.prog5project.domain.Role;
import be.kdg.prog5.prog5project.domain.Size;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class GarmentRepositoryTest {
    @Autowired
    private GarmentRepository sut;
    @Autowired
    private GarmentInfoRepository sutGarmentInfo;
    @Autowired
    private TestHelper testHelper;

    @Test
    @Transactional
    public void shouldDeleteGarmentAndGarmentInfo() {
        // Arrange
        var user = testHelper.createUser("john.doe@example.com", "password", Role.ROLE_USER);
        var garmentInfo = testHelper.createGarmentInfo(LocalDate.of(2022, 6, 10), 25.75);
        var garment = testHelper.createGarment("jacket", "red", Size.M, garmentInfo);

        // Act
        sut.delete(garment);

        // Assert
        assertFalse(sut.existsById(garment.getId()));
        assertFalse(sutGarmentInfo.existsById(garmentInfo.getId()));
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}
