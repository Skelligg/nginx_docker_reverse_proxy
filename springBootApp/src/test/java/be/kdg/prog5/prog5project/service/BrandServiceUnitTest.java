package be.kdg.prog5.prog5project.service;

import be.kdg.prog5.prog5project.repository.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
@ActiveProfiles("test")
public class BrandServiceUnitTest {
    @Autowired
    private BrandService sut;
    @MockitoBean
    private BrandRepository brandRepository;
}
