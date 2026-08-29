package org.nioun.essentials.marchambulant.repository;

import org.nioun.essentials.marchambulant.model.User;
import org.nioun.essentials.marchambulant.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

User findByEmail(String email);
User findByFirstName(String name);

/* @EntityGraph(value = "User.withProducts" , type = EntityGraph.EntityGraphType.FETCH)
List<Product> findAllWithProducts(); */

@EntityGraph( attributePaths = {"productsusr"}  )
User findOneById(Long id);

}
