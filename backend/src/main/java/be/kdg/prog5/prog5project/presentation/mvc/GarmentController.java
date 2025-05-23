package be.kdg.prog5.prog5project.presentation.mvc;

import be.kdg.prog5.prog5project.domain.Brand;
import be.kdg.prog5.prog5project.domain.Garment;
import be.kdg.prog5.prog5project.domain.GarmentInfo;
import be.kdg.prog5.prog5project.presentation.mvc.viewmodels.GarmentViewModel;
import be.kdg.prog5.prog5project.service.BrandService;
import be.kdg.prog5.prog5project.service.GarmentService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/garments")
public class GarmentController {
    private static final Logger logger = LoggerFactory.getLogger(GarmentController.class);
    private final GarmentService garmentService;
    private final BrandService brandService;

    public GarmentController(GarmentService garmentService, BrandService brandService) {
        this.garmentService = garmentService;
        this.brandService = brandService;
    }

    @GetMapping
    public String getGarments(Model model) {
        logger.debug("Getting Garments page");
        model.addAttribute("garments", garmentService.getAllGarments());
        return "AllGarments";
    }

    @GetMapping("/details")
    public String showGarmentDetails(@RequestParam("garmentId") int garmentId, Model model) {
        Garment garment = garmentService.findGarmentById(garmentId);
        List<Brand> brands = garmentService.getBrandsByGarment(garment);
        model.addAttribute("brands", brands);
        model.addAttribute("garment", garment);
        return "garmentdetails";
    }

    @PostMapping("/deletefrombrand")
    public String deleteGarment(
            @RequestParam("garmentId") int garmentId,
            @RequestParam("brandId") int brandId
    ) {
        try {
            garmentService.deleteGarment(garmentId);
        } catch (Exception e) {
            logger.error("Failed to delete garment with ID: {}", garmentId, e);
        }
        return "redirect:/brands/details?brandId=" + brandId;
    }

    @PostMapping("/delete")
    public String deleteGarment(@RequestParam("garmentId") int garmentId) {
        garmentService.deleteGarment(garmentId);
        return "redirect:/garments";
    }


    @GetMapping("/add")
    public String showAddGarment(Model model) {
        model.addAttribute("garment", new GarmentViewModel());
        model.addAttribute("brands", brandService.getAllBrands()); // Fetch all available brands
        logger.debug("Showing Add Garment page");
        return "AddGarment";
    }


    @PostMapping("/add")
    public String processAddGarment(@Valid @ModelAttribute("garment") GarmentViewModel vm, BindingResult errors) {
        if (errors.hasErrors()) {
            errors.getAllErrors().forEach(error -> logger.error(error.toString()));
            return "AddGarment";
        }

        Garment garment = new Garment(vm.getStyleName(), vm.getColour(), vm.getSize());
        GarmentInfo garmentInfo = new GarmentInfo(vm.getProductionDate(), vm.getCostOfProduction());
        List<Brand> brands = brandService.findAllByIdIn(vm.getBrandIds());
        garmentService.addGarment(garment, garmentInfo, brands);
        logger.debug("Added Garment");
        return "redirect:/allgarments";
    }

    @GetMapping("/filter")
    public String filterGarments(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate productionDate,
            @RequestParam(required = false) Double costOfProduction,
            Model model
    ) {
        List<Garment> filteredGarments = garmentService.getGarmentsByCriteria(productionDate, costOfProduction);
        model.addAttribute("garments", filteredGarments);
        logger.debug("Filtered Garments");
        return "AllGarments";
    }

}
