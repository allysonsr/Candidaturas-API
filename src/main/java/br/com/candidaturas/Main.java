package br.com.candidaturas;

import br.com.candidaturas.model.StatusCandidatura;
import br.com.candidaturas.model.Vaga;

public class Main {

    public static void main(String[] args) {

        Vaga vaga = new Vaga(
            "Sankhya",
            "Analista de suporte jr",
            StatusCandidatura.APLICADA
        );

        System.out.println(vaga.empresa());
        System.out.println(vaga.status().mensagem());
    }
}