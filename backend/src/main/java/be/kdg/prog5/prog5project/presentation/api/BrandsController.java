package be.kdg.prog5.prog5project.presentation.api;

import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.presentation.api.dtos.BrandDto;
import be.kdg.prog5.prog5project.presentation.api.dtos.BrandMapper;
import be.kdg.prog5.prog5project.presentation.api.dtos.NewBrandDto;
import be.kdg.prog5.prog5project.presentation.api.dtos.UpdateBrandDto;
import be.kdg.prog5.prog5project.security.UserDetailsImpl;
import be.kdg.prog5.prog5project.service.BrandService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/brands")
public class BrandsController {
    private static final Logger logger = LoggerFactory.getLogger(BrandsController.class);
    private final BrandService brandService;
    private final BrandMapper brandMapper;

    public BrandsController(BrandService brandService, BrandMapper brandMapper) {
        this.brandService = brandService;
        this.brandMapper = brandMapper;
    }


    @GetMapping("{brandName}")
    public ResponseEntity<List<BrandDto>> getBrandsByName(@PathVariable("brandName") String name) {
        var brands = brandService.getBrandsByName(name);
        if (!brands.isEmpty()) {
            return ResponseEntity.ok(brandMapper.toBrandDtoList(brands));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_USER')")
    public ResponseEntity<?> createBrand(@RequestBody @Valid NewBrandDto newBrand, BindingResult bindingResult,  @AuthenticationPrincipal UserDetailsImpl userDetails) {

        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);

        }

        long userId = userDetails.getUserId();

        var addedBrandOptional = brandService.addBrand(newBrand.brandName(), newBrand.countryOfOrigin(), newBrand.ceo(), userId);
        if (addedBrandOptional.isPresent()) {
            var addedBrand = addedBrandOptional.get();
            return new ResponseEntity<>(
                    brandMapper.toBrandDto(addedBrand), CREATED //201
            );
        } else {
            return ResponseEntity.badRequest().build(); //400
        }
    }

    @PatchMapping("{id}")
    public ResponseEntity<Void> updateBrand(@PathVariable("id") int id,
                                            @RequestBody @Valid UpdateBrandDto updatedBrand,
                                            @AuthenticationPrincipal UserDetailsImpl userDetails,
                                            HttpServletRequest request) {
        if (updatedBrand.ceo() == null || updatedBrand.ceo().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        long currentUserId = userDetails.getUserId();

        Brand brand = brandService.getBrandById(id);
        long brandOwnerId = brand.getUser().getId();

        if (currentUserId == brandOwnerId || request.isUserInRole("ROLE_ADMIN")) {
            if (brandService.updateCeo(id, updatedBrand.ceo())) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        }
        else {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); // 403

        }

    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteBrand(@PathVariable("id") int id, @AuthenticationPrincipal UserDetailsImpl userDetails) {

        var brand = brandService.getBrandById(id);
        if (brand != null) {
            brandService.deleteBrand(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
