package com.spring.reactive.reactive_with_mangodb.mapper;

import com.spring.reactive.reactive_with_mangodb.entity.Product;
import com.spring.reactive.reactive_with_mangodb.dto.ProductDTO;
import com.spring.reactive.reactive_with_mangodb.dto.ProductRequest;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public  static ProductDTO mapToProductDTO(Product product)
    {
        return ProductDTO.builder ()
                .name ( product.getName ())
                .qty ( product.getQty () )
                .price ( product.getPrice ())
                .build ();
    }

    public static Product mapToProduct(ProductDTO product)
    {
        return Product.builder ()
                .name ( product.getName ())
                .qty ( product.getQty () )
                .price ( product.getPrice ())
                .build ();
    }

    public  static Product mapToProduct(ProductRequest product)
    {
        return Product.builder ()
                .name ( product.name ())
                .qty ( product.qty ())
                .price ( product.price ())
                .build ();
    }
}
