package org.nioun.essentials.marchambulant.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.nioun.essentials.marchambulant.model.Order;
import java.util.List;


@Repository
public interface OrderRepository extends JpaRepository<Order,Integer>{

    /* @EntityGraph(value="graph.Order.items",type=EntityGraph.EntityGraphType.FETCH)
    List<Order> findAllWithOrderItemAndProduct(); */

    @EntityGraph(attributePaths = {"OrderItem"})
    Order findOneById(Long id);

}
