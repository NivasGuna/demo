package springpractice.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import springpractice.demo.dto.ProductDto;
import springpractice.demo.mapper.ProductMapper;
import springpractice.demo.repository.ProductRepository;
import springpractice.demo.service.ProductService;


@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private ProductRepository productRepository;
    private ProductMapper productMapper;

    @Override
    public List<ProductDto> getProducts() {

        return productRepository.findAll().stream().map(e-> productMapper.toProductDto(e)).toList();

         }

}
