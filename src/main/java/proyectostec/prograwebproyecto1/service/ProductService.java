package proyectostec.prograwebproyecto1.service;

import org.springframework.stereotype.Service;
import proyectostec.prograwebproyecto1.data.Product;
import proyectostec.prograwebproyecto1.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Iterable<Product> getAllProduct(){
        return productRepository.findAll();
    }
}