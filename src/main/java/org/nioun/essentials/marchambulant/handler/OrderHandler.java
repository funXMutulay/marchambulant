package org.nioun.essentials.marchambulant.handler;

import org.nioun.essentials.marchambulant.model.Order;
import org.nioun.essentials.marchambulant.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderHandler {

    private final OrderRepository commandRepo;

    public OrderHandler(OrderRepository commandRepo){
        this.commandRepo = commandRepo;
    }

    public Order saveCommand(Order Order){
        return  commandRepo.save(Order);
    }

}
