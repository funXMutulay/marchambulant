package org.nioun.essentials.marchambulant.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.nioun.essentials.marchambulant.model.Order;


@Repository
public interface OrderRepository extends JpaRepository<Order,Integer>{

}
