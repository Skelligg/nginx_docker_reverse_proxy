package be.kdg.prog5.prog5project.presentation.mvc.viewmodels;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public class BrandViewModel {
    @NotBlank(message = "Mandatory Field")
    @Size(min=1,max=50)
    private String brandName;
    @NotBlank(message="Mandatory Field")
    private String countryOfOrigin;
    @NotBlank(message="Mandatory Field")
    private String ceo;

    private List<Integer> garmentIds;

    public BrandViewModel() {
    }

    public List<Integer> getGarmentIds() {
        return garmentIds;
    }

    public void setGarmentIds(List<Integer> garmentIds) {
        this.garmentIds = garmentIds;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getCountryOfOrigin() {
        return countryOfOrigin;
    }

    public void setCountryOfOrigin(String countryOfOrigin) {
        this.countryOfOrigin = countryOfOrigin;
    }

    public String getCeo() {
        return ceo;
    }

    public void setCeo(String ceo) {
        this.ceo = ceo;
    }
}
