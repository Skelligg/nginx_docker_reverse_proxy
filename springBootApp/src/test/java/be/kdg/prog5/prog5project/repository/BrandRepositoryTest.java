package be.kdg.prog5.prog5project.repository;

import be.kdg.prog5.prog5project.TestHelper;
import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.domain.Role;
import be.kdg.prog5.prog5project.domain.Size;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class BrandRepositoryTest {

    @Autowired
    private BrandRepository sut;

    @Autowired
    private TestHelper testHelper;

    @Test
    public void shouldFindWithGarmentAndUser() {
        //Arrange
        var user = testHelper.createUser("michael@kdg.be","123", Role.ROLE_USER);
        var brand = testHelper.createBrand("adidas","Germany","John Doe",user);
        var garmentInfo = testHelper.createGarmentInfo(LocalDate.of(2022, 8, 15),18.50);
        var garment = testHelper.createGarment("tshirt","blue", Size.L,garmentInfo);
        var producer = testHelper.createProducer("Gamma Textile Co.","Vietnam", LocalTime.of(9, 30),garment,brand);

        //Act
        var retrievedBrand = sut.findWithGarmentAndUser(brand.getId());

        // Assert
        assertTrue(retrievedBrand.isPresent());
        var b = retrievedBrand.get();
        assertEquals("adidas", b.getBrandName());
        assertEquals("Germany", b.getCountryOfOrigin());
        assertEquals("John Doe", b.getCeo());

        var u = b.getUser();
        assertNotNull(u);
        assertEquals("michael@kdg.be", u.getEmail());
        assertEquals("123", u.getPassword());
        assertEquals(Role.ROLE_USER, u.getRole());

        assertNotNull(b.getProducers());
        assertFalse(b.getProducers().isEmpty());

        var p = b.getProducers().get(0);
        assertEquals("Gamma Textile Co.", p.getFactoryName());
        assertEquals("Vietnam", p.getLocation());
        assertEquals(LocalTime.of(9, 30), p.getProductionTime());

        var g = p.getGarment();
        assertNotNull(g);
        assertEquals("tshirt", g.getStyleName());
        assertEquals("blue", g.getColour());
        assertEquals(Size.L, g.getSize());
    }

    @Test
    public void shouldThrowExceptionWhenBrandNameIsDuplicate() {
        // Arrange
        var user = testHelper.createUser("john.doe@example.com", "password", Role.ROLE_USER);
        var brand1 = testHelper.createBrand("Adidas", "Germany", "John Doe", user);
        var brand2 = new Brand("Adidas", "USA", "Jane Doe", user);
        sut.save(brand1);

        // Act

        Executable action = () -> sut.save(brand2);

        // Assert
        assertThrows(DataIntegrityViolationException.class, action);
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}
