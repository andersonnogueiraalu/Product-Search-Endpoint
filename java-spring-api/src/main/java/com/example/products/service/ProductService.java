package com.example.products.service;

import com.example.products.model.Product;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final List<Product> products = Arrays.asList(
        new Product(1L, "Notebook Dell Inspiron 15", "Notebook para uso geral com processador Intel Core i5", "Informatica", 3499.90),
        new Product(2L, "Notebook Lenovo IdeaPad", "Notebook ultrafino com bateria de longa duração", "Informatica", 2899.90),
        new Product(3L, "Mouse sem fio Logitech MX Master", "Mouse ergonômico com precisão avançada", "Periféricos", 549.90),
        new Product(4L, "Teclado mecânico Redragon Kumara", "Teclado mecânico com switches azuis, retroiluminado", "Periféricos", 299.90),
        new Product(5L, "Monitor LG 27 IPS Full HD", "Monitor com painel IPS, 75Hz e tempo de resposta 5ms", "Monitores", 1299.90),
        new Product(6L, "Headset Gamer HyperX Cloud", "Headset com som surround 7.1 e microfone destacável", "Áudio", 399.90),
        new Product(7L, "SSD Kingston 480GB", "Armazenamento SSD SATA com leitura de 500MB/s", "Armazenamento", 279.90),
        new Product(8L, "Placa de Vídeo RTX 3060", "GPU NVIDIA com 12GB GDDR6, excelente para jogos", "Placas de Vídeo", 2199.90),
        new Product(9L, "Cadeira Gamer DXRacer", "Cadeira ergonômica com apoio lombar e reclinável", "Móveis", 1599.90),
        new Product(10L, "Webcam Logitech C920", "Webcam Full HD 1080p com microfone estéreo integrado", "Periféricos", 449.90)
    );

    public List<Product> search(String term) {
        if (term == null || term.isBlank()) {
            return products;
        }

        String termLower = term.toLowerCase();

        return products.stream()
            .filter(p ->
                p.getName().toLowerCase().contains(termLower) ||
                p.getDescription().toLowerCase().contains(termLower) ||
                p.getCategory().toLowerCase().contains(termLower)
            )
            .collect(Collectors.toList());
    }

    public List<Product> getAll() {
        return products;
    }
}
