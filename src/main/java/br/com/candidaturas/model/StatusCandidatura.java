package br.com.candidaturas.model;
public enum StatusCandidatura {
    APLICADA,
    EM_ANALISE,
    ENTREVISTA,
    APROVADA,
    RECUSADA;

    public String mensagem() {
        return switch (this) {
            case APLICADA -> "Candidatura enviada";
            case EM_ANALISE -> "Aguardando retorno da empresa";
            case ENTREVISTA -> "Entrevista!";
            case APROVADA -> "Parabéns! Você foi aprovado!";
            case RECUSADA -> "Não foi dessa vez!";           
        };
    }
}
