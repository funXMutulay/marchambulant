package org.nioun.essentials.marchambulant.repository;

import org.nioun.essentials.marchambulant.model.Privilege;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.lang.String;
import java.util.List;


@Repository
public interface PrivilegeRepository extends JpaRepository<Privilege , Long> {
 Privilege  findByName(String name);
}
