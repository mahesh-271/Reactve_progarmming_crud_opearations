package com.spring.reactive.reactive_with_mangodb.data;

import com.spring.reactive.reactive_with_mangodb.dto.ProductRequest;
import com.spring.reactive.reactive_with_mangodb.mapper.ProductMapper;
import com.spring.reactive.reactive_with_mangodb.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ProductSavedData implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {

        var request = new ProductRequest ( "ipone", 15, 100000 );

        productRepository.save ( ProductMapper.mapToProduct ( request ) );

        log.info ( "Product saved successfully" );
    }
}

