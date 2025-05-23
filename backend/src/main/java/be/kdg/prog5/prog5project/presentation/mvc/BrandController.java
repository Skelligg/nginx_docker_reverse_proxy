package be.kdg.prog5.prog5project.presentation.mvc;

import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.domain.Garment;
import be.kdg.prog5.prog5project.exceptions.EntityNotFoundException;
import be.kdg.prog5.prog5project.presentation.mvc.viewmodels.BrandViewModel;
import be.kdg.prog5.prog5project.security.UserDetailsImpl;
import be.kdg.prog5.prog5project.service.BrandService;
import be.kdg.prog5.prog5project.service.GarmentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/brands")
public class BrandController {
    private static final Logger logger = LoggerFactory.getLogger(BrandController.class);
    private final BrandService brandService;
    private final GarmentService garmentService;

    public BrandController(BrandService brandService, GarmentService garmentService) {
        this.brandService = brandService;
        this.garmentService = garmentService;
    }

    @GetMapping
    public String getBrands(Model model, @AuthenticationPrincipal UserDetailsImpl userDetails, HttpServletRequest request) {
        logger.debug("getting brands page");
        long userId = userDetails.getUserId();
        if (request.isUserInRole("ROLE_ADMIN")) {
            model.addAttribute("brands", brandService.getAllBrands());
        }
        else {
            model.addAttribute("brands", brandService.getAllBrandsByUserId(userId));
        }
        return "AllBrands";
    }

    @GetMapping("/details")
    public String showBrandDetails(@RequestParam("brandId") int brandId, Model model) {
        Brand brand = brandService.getBrandById(brandId);
        List<Garment> garments = brandService.getGarmentsByBrand(brand);
        model.addAttribute("brand", brand);
        model.addAttribute("garments", garments);
        return "branddetails";
    }


    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleEntityNotFoundException(EntityNotFoundException ex, Model model) {
        logger.warn("Entity not found: {}", ex.getMessage());
        model.addAttribute("error", ex.getMessage());
        model.addAttribute("status", HttpStatus.NOT_FOUND.value());
        model.addAttribute("timestamp", java.time.LocalDateTime.now());
        return "genericError";
    }

    @PostMapping("/deletefromgarment")
    public String deleteBrand(
            @RequestParam("brandId") int brandId,
            @RequestParam("garmentId") int garmentId // Include garmentId for redirection
    ) {
        try {
            brandService.deleteBrand(brandId); // Ensure this service method exists
        } catch (Exception e) {
            logger.error("Failed to delete brand with ID: {}", brandId, e);
        }
        // Include garmentId in the redirect URL
        return "redirect:/garments/details?garmentId=" + garmentId;
    }


    @GetMapping("/add")
    public String showAddBrand(Model model) {
        model.addAttribute("brand", new BrandViewModel());
        model.addAttribute("garments", garmentService.getAllGarments());
        return "AddBrand";
    }

    @PostMapping("/add")
    public String processAddBrand(@Valid @ModelAttribute("brand") BrandViewModel viewmodel,
                                  BindingResult errors, @AuthenticationPrincipal UserDetailsImpl userDetails) {
        if (errors.hasErrors()) {
            errors.getAllErrors().forEach(error -> logger.error(error.toString()));
            return "AddBrand";
        }

        long userId = userDetails.getUserId();
        List<Garment> garments = garmentService.findAllByIdIn(viewmodel.getGarmentIds());
        logger.debug("!!!All garment IDs added : {}", garments);
        brandService.addBrand(viewmodel.getBrandName(), viewmodel.getCeo(), viewmodel.getCountryOfOrigin(), userId);
        return "redirect:/brands";
    }


    @GetMapping("/filter")
    public String filterBrands(
            @RequestParam(required = false) String brandName,
            Model model) {

        List<Brand> filteredBrands;
        if (brandName != null && !brandName.isEmpty()) {
            filteredBrands = brandService.getBrandsByName(brandName);
        }
        else {
            filteredBrands = brandService.getAllBrands();
        }

        model.addAttribute("brands", filteredBrands);
        return "AllBrands";
    }

    @PostMapping("/delete")
    public String deleteBrand(@RequestParam("brandId") int brandId) {
        brandService.deleteBrand(brandId);
        return "redirect:/brands";
    }

}
