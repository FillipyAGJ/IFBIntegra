package com.ifb.integra.ifbintegra.integra.repository;

import com.ifb.integra.ifbintegra.integra.model.ProducaoTecnica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProducaoBibliograficaRepository extends JpaRepository<ProducaoTecnica, Long> {
}
