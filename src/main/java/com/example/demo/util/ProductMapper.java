package com.example.demo.util;

import com.example.demo.dto.ProductDTO;
import com.example.demo.repository.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.web.bind.annotation.Mapping;

@Mapper
public class ProductMapper {

    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    @Mapping(source = "nombre", target = "name")
    @Mapping(source = "precio", target = "price")
    ProductDTO productToProductDTO(Product product);

    @Mapping(source = "name", target = "nombre")
    @Mapping(source = "price", target = "precio")
    Producto productDTOToProduct(ProductDTO productDTO);
}
