package com.spring.reactive.reactive_with_mangodb.controller;

import com.spring.reactive.reactive_with_mangodb.dto.ProductDTO;
import com.spring.reactive.reactive_with_mangodb.dto.ProductRequest;
import com.spring.reactive.reactive_with_mangodb.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/create")
    public Mono<ProductDTO> createProduct(@RequestBody ProductRequest productRequest)
    {
        return productService.createProduct(productRequest);
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Mono<ProductDTO>> getProductById(@PathVariable String id){

        return ResponseEntity.status ( HttpStatus.OK )
                .body ( productService.getProductById(id) );

    }
    @GetMapping("/getAllData")
    public ResponseEntity<Flux<ProductDTO>> getAllData(){

        return  ResponseEntity
                .status ( HttpStatus.OK )
                .body (productService.getAllProducts());
    }
}
