package org.nioun.essentials.marchambulant.service;

import java.util.List;
import java.util.Optional;

import org.nioun.essentials.marchambulant.handler.InventoryHandler;
import org.nioun.essentials.marchambulant.model.Order;
import org.nioun.essentials.marchambulant.handler.InventoryHandler;
import org.nioun.essentials.marchambulant.handler.OrderHandler;

public interface OrderService {

    

     List<Order> findAll();

     Order findById(int id);

     void delete(int id);

     void save(Order order);
     
     //Order placeAOrder(Order order);
	

}
