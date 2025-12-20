package org.nioun.essentials.marchambulant.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.nioun.essentials.marchambulant.model.Employer;


@Repository
public interface EmployerRepository extends JpaRepository<Employer,Integer>{

}
