package com.example.products.controller;

import com.example.products.model.Product;
import com.example.products.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Busca produtos por termo de pesquisa.
     *
     * Exemplo: GET /products/search?term=notebook
     *
     * @param term Termo de pesquisa (opcional). Quando omitido, retorna todos os produtos.
     * @return Lista de produtos que correspondem ao termo buscado.
     */
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> search(
            @RequestParam(required = false, defaultValue = "") String term) {

        List<Product> results = productService.search(term);

        Map<String, Object> response = new HashMap<>();
        response.put("term", term);
        response.put("total", results.size());
        response.put("products", results);

        return ResponseEntity.ok(response);
    }

    /**
     * Lista todos os produtos disponíveis.
     *
     * Exemplo: GET /products
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(productService.getAll());
    }
}
