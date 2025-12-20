package org.nioun.essentials.marchambulant.service;

import java.util.List;

import org.nioun.essentials.marchambulant.model.Client;


public interface ClientService {

     List<Client> findAll();

     Client getById(int id);

     Client saveClient(Client client );

     Client updateClient (int id);

     void deleteClient (int id);

}
