package com.spring.reactive.reactive_with_mangodb.service;

import com.spring.reactive.reactive_with_mangodb.entity.Product;
import com.spring.reactive.reactive_with_mangodb.dto.ProductDTO;
import com.spring.reactive.reactive_with_mangodb.dto.ProductRequest;
import com.spring.reactive.reactive_with_mangodb.mapper.ProductMapper;
import com.spring.reactive.reactive_with_mangodb.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Mono<ProductDTO> createProduct(ProductRequest productRequest) {

        if (productRequest == null) {
            return Mono.error ( () -> {
                throw new RuntimeException ( "ProductRequest is null" );
            } );
        }
        return productRepository.save ( ProductMapper.mapToProduct ( productRequest ) )
                .flatMap ( product -> Objects.nonNull ( product )
                        ? Mono.just ( ProductMapper.mapToProductDTO ( product ) )
                        .log ( "Product retured successfully" )

                        : Mono.empty () ).log ();
    }
    public Flux<ProductDTO> getAllProducts() {

        return productRepository.findAll ()
                .flatMap ( product -> {
                    if (product.getId () != null) {
                        return Mono.just ( ProductMapper.mapToProductDTO ( product ) );
                    }
                    return Mono.empty ();
                } );
    }
    public Mono<ProductDTO> getProductById(String id) {

       return productRepository.findById ( id )
                .map ( product -> product.getId () !=null ?
        ProductMapper.mapToProductDTO (  product) :  ProductDTO.builder ().build ());
    }

    public Mono<ProductDTO> updatepProduct(ProductRequest productRequest){

        return productRepository.findById ( productRequest.name ())
                .flatMap ( product -> {
                    if(product.getId ()!=null){
                        Product productData = ProductMapper.mapToProduct ( productRequest );
                        Mono<Product> savedProductData = productRepository.save ( productData );
                        return Mono.just (ProductMapper.mapToProductDTO ( Objects.requireNonNull ( savedProductData.block () ) ) );
                    }
                    return Mono.empty ();} );
    }
}


