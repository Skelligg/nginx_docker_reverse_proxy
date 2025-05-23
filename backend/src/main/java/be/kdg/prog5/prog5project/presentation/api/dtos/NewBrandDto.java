package be.kdg.prog5.prog5project.presentation.api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NewBrandDto (
        @NotBlank(message = "Brand name cannot be empty")
        @Size(min = 2, max = 100, message = "Brand name must be between 2 and 100 characters")
        String brandName,
        @NotBlank(message = "Country of origin cannot be empty")
        @Size(min = 2, max = 100, message = "Country must be between 2 and 100 characters")
        String countryOfOrigin,
        @NotBlank(message = "CEO cannot be empty")
        @Size(min = 2, max = 100, message = "Country must be between 2 and 100 characters")
        String ceo
) {
}
