package com.ifb.integra.ifbintegra.integra.service;

import com.ifb.integra.ifbintegra.integra.api.dto.DocenteResponse;
import com.ifb.integra.ifbintegra.integra.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DocenteService {

    private final DocenteRepository docenteRepository;
    private final FormacaoAcademicaRepository formacaoAcademicaRepository;
    private final ProducaoBibliograficaRepository producaoBibliograficaRepository;
    private final ProducaoTecnicaRepository producaoTecnicaRepository;
    private final AreaAtuacaoRepository areaAtuacaoRepository;

    public Page<DocenteResponse>
}
