package com.ifb.integra.ifbintegra.integra.api.dto;

public record DocenteRequest (
        String nome,
        String campus,
        String email,
        String lattes,
        String orcid,
        String resumo,
        String urlPagina
) {}
