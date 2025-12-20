package org.nioun.essentials.marchambulant.service;

import java.util.List;

import org.nioun.essentials.marchambulant.model.Product;
import org.springframework.web.multipart.MultipartFile;

public interface ProductService {

     List<Product> findAll();

     Product getProduct(Integer id);

     Product saveProduct(Product product);

     Product updateProduct (int id);

     void deleteProduct (int id);


}
