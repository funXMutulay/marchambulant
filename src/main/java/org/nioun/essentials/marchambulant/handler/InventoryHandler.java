package org.nioun.essentials.marchambulant.handler;

import org.nioun.essentials.marchambulant.model.Product;
import org.nioun.essentials.marchambulant.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryHandler {

    private final ProductRepository productRepository;

    public InventoryHandler(ProductRepository productRepository){this.productRepository = productRepository;}

    public Product updateProductDetails(Product product){
        if(product.getPrix() > 5000){
            throw new RuntimeException(" BDFL on cockpit ... ") ;
        }

        return productRepository.save(product);
    }

    public Product getProduct(Integer id){
        return productRepository.findById(id).get();
    }

    
}
