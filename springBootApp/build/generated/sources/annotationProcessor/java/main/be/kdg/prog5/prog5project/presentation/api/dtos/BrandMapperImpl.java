package be.kdg.prog5.prog5project.presentation.api.dtos;

import be.kdg.prog5.prog5project.domain.Brand;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-05-21T15:23:27+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.7 (Microsoft)"
)
@Component
public class BrandMapperImpl implements BrandMapper {

    @Override
    public BrandDto toBrandDto(Brand brand) {
        if ( brand == null ) {
            return null;
        }

        int id = 0;
        String brandName = null;
        String countryOfOrigin = null;
        String ceo = null;

        id = brand.getId();
        brandName = brand.getBrandName();
        countryOfOrigin = brand.getCountryOfOrigin();
        ceo = brand.getCeo();

        BrandDto brandDto = new BrandDto( id, brandName, countryOfOrigin, ceo );

        return brandDto;
    }

    @Override
    public List<BrandDto> toBrandDtoList(List<Brand> brands) {
        if ( brands == null ) {
            return null;
        }

        List<BrandDto> list = new ArrayList<BrandDto>( brands.size() );
        for ( Brand brand : brands ) {
            list.add( toBrandDto( brand ) );
        }

        return list;
    }
}
