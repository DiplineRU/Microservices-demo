package com.example.productservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;
import java.util.Arrays;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping
    public List<Map<String,Object>> all() {
        return Arrays.asList(
            Map.of("id", 1, "name", "Product One"),
            Map.of("id", 2, "name", "Product Two")
        );
    }
}
