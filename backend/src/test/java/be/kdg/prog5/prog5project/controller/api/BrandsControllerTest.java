package be.kdg.prog5.prog5project.controller.api;

import be.kdg.prog5.prog5project.TestHelper;
import be.kdg.prog5.prog5project.domain.Role;
import be.kdg.prog5.prog5project.domain.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;


import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;



@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
public class BrandsControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private TestHelper testHelper;

    private User user1;
    private User user2;
    private User admin;

    @BeforeEach
    void setUp() {
        user1 = testHelper.createUser("michael@kdg.be","123", Role.ROLE_USER);
        user2 = testHelper.createUser("matthew@kdg.be","123", Role.ROLE_USER);
        admin = testHelper.createUser("admin@kdg.be","123", Role.ROLE_ADMIN);
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }

    // Patch Tests

    @Test
    @WithUserDetails(value ="michael@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldUpdateCeoIfUserIsOwner() throws Exception {
        var brand = testHelper.createBrand("Zara", "Spain", "Old CEO", user1);

        mockMvc.perform(
                patch("/api/brands/" + brand.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "ceo": "New CEO"
                                }
                                """)
                .with(csrf())
        )
                .andExpect(status().isNoContent());

    }

    @Test
    @WithUserDetails(value ="admin@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldUpdateCeoIfUserIsAdmin() throws Exception {
        var brand = testHelper.createBrand("Zara", "Spain", "Old CEO", user1);

        mockMvc.perform(
                        patch("/api/brands/" + brand.getId())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                {
                                    "ceo": "New CEO"
                                }
                                """)
                                .with(csrf())
                )
                .andExpect(status().isNoContent());

    }

    @Test
    @WithUserDetails(value ="matthew@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnForbiddenIfUserIsNotOwnerOrAdmin() throws Exception {
        var brand = testHelper.createBrand("Zara", "Spain", "Old CEO", user1);

        mockMvc.perform(
                        patch("/api/brands/" + brand.getId())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                {
                                    "ceo": "New CEO"
                                }
                                """)
                                .with(csrf())
                )
                .andExpect(status().isForbidden());
    }

    @Test
    @WithUserDetails(value ="michael@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnBadRequestIfCeoIsEmpty() throws Exception {
        var brand = testHelper.createBrand("Zara", "Spain", "Old CEO", user1);

        mockMvc.perform(
                        patch("/api/brands/" + brand.getId())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                {
                                    "ceo": ""
                                }
                                """)
                                .with(csrf())
                )
                .andExpect(status().isBadRequest());

    }

    // Delete Tests

    @Test
    @WithUserDetails(value ="michael@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldNotDeleteIfUserIsNotAdmin() throws Exception {
        var brand = testHelper.createBrand("Zara", "Spain", "Old CEO", user1);

        mockMvc.perform(
                        delete("/api/brands/" + brand.getId())
                                .with(csrf())
                )
                .andExpect(status().isForbidden());
    }

    @Test
    @WithUserDetails(value ="admin@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldDeleteIfUserIsAdmin() throws Exception {
        var brand = testHelper.createBrand("Zara", "Spain", "Old CEO", user1);

        mockMvc.perform(
                        delete("/api/brands/" + brand.getId())
                                .with(csrf())
                )
                .andExpect(status().isNoContent());

    }

    // GetBrandsByName Tests

    @Test
    @WithUserDetails(value ="admin@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnBrandsIfFound() throws Exception {
        var brand1 = testHelper.createBrand("Zara", "Spain", "Old CEO", user1);
        var brand2 = testHelper.createBrand("Adidas", "Germany", "New CEO", user1);

        mockMvc.perform(get("/api/brands/" + "Zara"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].brandName").value("Zara"));
    }

    @Test
    @WithUserDetails(value ="admin@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnNotFoundIfNoBrandsMatch() throws Exception {
        mockMvc.perform(get("/api/brands/" + "NonExistentBrand"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithUserDetails(value ="admin@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnNotFoundIfNameIsEmpty() throws Exception {
        mockMvc.perform(get("/api/brands/"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithUserDetails(value ="admin@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnBrandsRegardlessOfCase() throws Exception {
        var brand1 = testHelper.createBrand("Zara", "Spain", "Old CEO", user1);
        var brand2 = testHelper.createBrand("zara", "Portugal", "New CEO", user1);

        mockMvc.perform(get("/api/brands/" + "zara"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].brandName").value("Zara"))
                .andExpect(jsonPath("$[1].brandName").value("zara"));
    }

    // Post Request Tests

    @Test
    @WithUserDetails(value = "michael@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldCreateBrandWhenInputIsValid() throws Exception {
        String json = """
        {
            "brandName": "Uniqlo",
            "countryOfOrigin": "Japan",
            "ceo": "Tadashi Yanai"
        }
        """;

        mockMvc.perform(post("/api/brands")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .with(csrf()))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.brandName").value("Uniqlo"))
                .andExpect(jsonPath("$.ceo").value("Tadashi Yanai"))
                .andExpect(jsonPath("$.countryOfOrigin").value("Japan"));
    }

    @Test
    @WithUserDetails(value = "michael@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnBadRequestWhenInputIsInvalid() throws Exception {
        String json = """
        {
            "brandName": "",
            "countryOfOrigin": "Japan",
            "ceo": ""
        }
        """;

        mockMvc.perform(post("/api/brands")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .with(csrf()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.brandName").exists())
                .andExpect(jsonPath("$.ceo").exists());
    }

    @Test
    void shouldRejectCreationWhenUserIsUnauthorized() throws Exception {
        String json = """
        {
            "brandName": "Uniqlo",
            "countryOfOrigin": "Japan",
            "ceo": "Tadashi Yanai"
        }
        """;

        mockMvc.perform(post("/api/brands")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .with(csrf()))
                .andExpect(status().isUnauthorized());
    }


}
