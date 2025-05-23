package be.kdg.prog5.prog5project.controller.mvc;

import be.kdg.prog5.prog5project.TestHelper;
import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.domain.Role;
import be.kdg.prog5.prog5project.domain.User;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.test.context.support.WithUserDetails;


import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
public class BrandControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private TestHelper testHelper;

    private User user1;
    private Brand brand1;
    private Brand brand2;

    @BeforeEach
    void setUp() {
        user1 = testHelper.createUser("michael@kdg.be","123", Role.ROLE_USER);

        brand1 = testHelper.createBrand("Zara", "Spain", "Ceo 1", user1);
        brand2 = testHelper.createBrand("Nike", "USA", "Ceo 2", user1);

    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }

    // get brand details tests

    @Test
    @WithUserDetails(value ="michael@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldShowBrandDetailsViewWithModel() throws Exception {
        mockMvc.perform(get("/brands/details")
                        .param("brandId", String.valueOf(brand1.getId())))
                .andExpect(status().isOk())
                .andExpect(view().name("branddetails"))
                .andExpect(model().attributeExists("brand"))
                .andExpect(model().attributeExists("garments"));
    }

    @Test
    @WithUserDetails(value ="michael@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnBadRequestIfBrandIdMissing() throws Exception {
        mockMvc.perform(get("/details"))
                .andExpect(status().isNotFound());
    }

    // filter by brand name tests

    @Test
    @WithUserDetails(value ="michael@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnAllBrandsWhenNoFilterProvided() throws Exception {
        mockMvc.perform(get("/brands/filter"))
                .andExpect(status().isOk())
                .andExpect(view().name("AllBrands"))
                .andExpect(model().attributeExists("brands"))
                .andExpect(model().attribute("brands", Matchers.hasSize(2)));
    }


    @Test
    @WithUserDetails(value ="michael@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnFilteredBrandsWhenBrandNameProvided() throws Exception {
        mockMvc.perform(get("/brands/filter").param("brandName", "Zara"))
                .andExpect(status().isOk())
                .andExpect(view().name("AllBrands"))
                .andExpect(model().attributeExists("brands"))
                .andExpect(model().attribute("brands", Matchers.hasSize(1)));
    }

    @Test
    @WithUserDetails(value ="michael@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnEmptyListIfNoMatchingBrand() throws Exception {
        mockMvc.perform(get("/brands/filter").param("brandName", "NonExistentBrand"))
                .andExpect(status().isOk())
                .andExpect(view().name("AllBrands"))
                .andExpect(model().attributeExists("brands"))
                .andExpect(model().attribute("brands", Matchers.empty()));
    }
}
