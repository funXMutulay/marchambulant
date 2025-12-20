package org.nioun.essentials.marchambulant.service;

import java.util.List;
import java.util.Optional;

import org.nioun.essentials.marchambulant.model.Employer;


public interface EmployerService {

     List<Employer> findAll();

     Optional<Employer> findById(int id);

     void delete(int id);

     void save(Employer employer);
	

}
