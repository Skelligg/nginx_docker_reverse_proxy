package be.kdg.prog5.prog5project.presentation.api.dtos;

import be.kdg.prog5.prog5project.domain.Brand;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BrandMapper {
    BrandDto toBrandDto(Brand brand);
    List<BrandDto> toBrandDtoList(List<Brand> brands);

}
