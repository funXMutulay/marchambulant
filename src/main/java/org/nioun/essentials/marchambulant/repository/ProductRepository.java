package org.nioun.essentials.marchambulant.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import org.nioun.essentials.marchambulant.model.User;
import org.nioun.essentials.marchambulant.model.Product;
import org.nioun.essentials.marchambulant.model.Categorie;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>{

   

    @Query(nativeQuery = true, value = "SELECT * FROM product WHERE categorie = :#{#categorie?.label()}")
List<Product> getByCategorie(@Param("categorie") Categorie categorie);

 @Query(value = "SELECT * FROM product WHERE categorie = ?1", nativeQuery = true)
    List<Product> findByCategorie(String categorie);

    @Query(value="SELECT * FROM p.product , u.user WHERE product.user_id=user.id", nativeQuery=true)    
    List<Product>  findByUser(User user);

    @Query(value="SELECT * FROM product ORDER BY RAND() LIMIT 10", nativeQuery=true)
    List<Product> findRandomProducts();

}