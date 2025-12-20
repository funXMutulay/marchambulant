package org.nioun.essentials.marchambulant.service;

import java.util.List;
import java.util.Optional;

import org.nioun.essentials.marchambulant.model.Facture;


public interface FactureService {

     List<Facture> findAll();

     Optional<Facture> findById(int id);

     void delete(int id);

     void save(Facture facture);
	

}
