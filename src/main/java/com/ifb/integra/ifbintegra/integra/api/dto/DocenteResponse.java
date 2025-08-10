package com.ifb.integra.ifbintegra.integra.api.dto;

public record DocenteResponse(
        Long id,
        String nome,
        String campus,
        String email,
        String lattes,
        String orcid,
        String urlPagina
) {}
