package be.kdg.prog5.prog5project.presentation.mvc.viewmodels;

import be.kdg.prog5.prog5project.domain.Size;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;
import java.util.List;

public class GarmentViewModel {
    @NotBlank(message = "Mandatory Field")
    @jakarta.validation.constraints.Size(min=1,max=50)
    private String styleName;
    @NotBlank(message = "Mandatory Field")
    @jakarta.validation.constraints.Size(min=1,max=20)
    private String colour;
    @NotNull(message = "Mandatory Field")
    private Size size;
    @NotNull(message = "Mandatory Field")
    @Past(message = "Date must be in the past")
    private LocalDate productionDate;
    @NotNull(message = "Mandatory Field")
    private double costOfProduction;
    private List<Integer> brandIds;

    public GarmentViewModel() {
    }

    public List<Integer> getBrandIds() {
        return brandIds;
    }

    public void setBrandIds(List<Integer> brandIds) {
        this.brandIds = brandIds;
    }

    public String getStyleName() {
        return styleName;
    }

    public void setStyleName(String styleName) {
        this.styleName = styleName;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }


    public LocalDate getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(LocalDate productionDate) {
        this.productionDate = productionDate;
    }

    public double getCostOfProduction() {
        return costOfProduction;
    }

    public void setCostOfProduction(double costOfProduction) {
        this.costOfProduction = costOfProduction;
    }
}
