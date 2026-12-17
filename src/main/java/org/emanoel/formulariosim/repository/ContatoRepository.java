package org.emanoel.formulariosim.repository;

import org.emanoel.formulariosim.entity.Contato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoRepository extends JpaRepository<Contato,Long>{
}