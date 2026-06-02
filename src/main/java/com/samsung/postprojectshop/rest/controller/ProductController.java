package com.samsung.postprojectshop.rest.controller;

import com.samsung.postprojectshop.domain.Product;
import com.samsung.postprojectshop.dto.ProductDtoShort;
import com.samsung.postprojectshop.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping(path = "product/{id}")
    public ProductDtoShort getById(@PathVariable(name = "id") long id){
        return productService.getById(id);
    }

    @PostMapping(path = "product")
    public ProductDtoShort create(@RequestBody ProductDtoShort dto){ return productService}

}
