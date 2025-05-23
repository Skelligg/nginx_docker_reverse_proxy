package be.kdg.prog5.prog5project.service;

import be.kdg.prog5.prog5project.TestHelper;
import be.kdg.prog5.prog5project.domain.Role;
import be.kdg.prog5.prog5project.repository.BrandRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@ActiveProfiles("test")
public class BrandServiceTest {
    @Autowired
    private BrandService sut;
    @Autowired
    private TestHelper testHelper;
    @Autowired
    private BrandRepository brandRepository;

    @Test
    public void shouldUpdateCeo() {
        // Arrange
        var user = testHelper.createUser("ceo@brand.com", "password", Role.ROLE_USER);
        var brand = testHelper.createBrand("Nike", "USA", "Old CEO", user);

        // Act
        sut.updateCeo(brand.getId(), "New CEO");

        // Assert
        var updatedBrand = brandRepository.findById(brand.getId()).orElseThrow();
        assertEquals("New CEO", updatedBrand.getCeo());
    }

    @Test
    void shouldNotUpdateCeoOfBrandThatDoesNotExist() {
        // Arrange
        int nonExistentBrandId = 99999;
        String newCeo = "Nonexistent CEO";

        // Act
        boolean result = sut.updateCeo(nonExistentBrandId, newCeo);

        // Assert
        assertFalse(result);
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}
