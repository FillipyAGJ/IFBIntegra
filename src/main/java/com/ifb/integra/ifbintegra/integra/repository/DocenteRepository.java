package com.ifb.integra.ifbintegra.integra.repository;

import com.ifb.integra.ifbintegra.integra.model.Docente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocenteRepository extends JpaRepository<Docente, Long> {
    List<Docente> findByNomeContainingIgnoreCase(String nome);
}
