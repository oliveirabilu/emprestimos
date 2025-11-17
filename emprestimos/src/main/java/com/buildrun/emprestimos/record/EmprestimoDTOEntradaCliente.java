package com.buildrun.emprestimos.record;

import jakarta.validation.constraints.NotBlank;

public record EmprestimoDTOEntradaCliente(
        Integer idade,
        @NotBlank
        String cpf,
        @NotBlank
        String nome,
        Double income,
        @NotBlank
        String location

) {
}
