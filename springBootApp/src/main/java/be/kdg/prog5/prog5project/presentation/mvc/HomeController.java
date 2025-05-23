package be.kdg.prog5.prog5project.presentation.mvc;

import be.kdg.prog5.prog5project.domain.Role;
import be.kdg.prog5.prog5project.domain.User;
import be.kdg.prog5.prog5project.security.UserDetailsImpl;
import be.kdg.prog5.prog5project.service.BrandService;
import be.kdg.prog5.prog5project.service.GarmentService;
import be.kdg.prog5.prog5project.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {
    private static final Logger logger = LoggerFactory.getLogger(GarmentController.class);
    private final GarmentService garmentService;
    private final BrandService brandService;
    private final UserService userService;

    public HomeController(GarmentService garmentService, BrandService brandService, UserService userService) {
        this.garmentService = garmentService;
        this.brandService = brandService;
        this.userService = userService;
    }

    @GetMapping("/")
    public String showHomePage(Model model, @AuthenticationPrincipal UserDetailsImpl userDetails) {

        if (userDetails != null) {
            long userId = userDetails.getUserId();
            User user = userService.findById(userId);
            Role role = user.getRole();
            model.addAttribute("garmentCount", garmentService.getAllGarments().size());

            if(role == Role.ROLE_ADMIN) {
                model.addAttribute("brandCount", brandService.getAllBrands().size());
            }
            else{
                model.addAttribute("brandCount", brandService.getAllBrandsByUserId(userId).size());
            }
        }
        else {
            model.addAttribute("brandCount", brandService.getAllBrands().size());
            model.addAttribute("garmentCount", garmentService.getAllGarments().size());

        }



        return "index";
    }
}
