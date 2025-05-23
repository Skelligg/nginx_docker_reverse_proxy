package be.kdg.prog5.prog5project.presentation.api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateBrandDto (
    @NotBlank(message = "Please Enter a Name")
    @Size(min = 2, max = 100, message = "Country must be between 2 and 100 characters")
    String ceo
){
}
