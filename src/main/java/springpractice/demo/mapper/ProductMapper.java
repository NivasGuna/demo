package springpractice.demo.mapper;

import org.mapstruct.Mapper;

import springpractice.demo.dto.ProductDto;
import springpractice.demo.entity.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toProductDto(Product product);

    Product toProduct(ProductDto productDto);

}
