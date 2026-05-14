package br.fiap.bank.atm.application;

import br.fiap.bank.atm.model.Conta;

public class AutorizacaoService {

    private Conta conta;

    public AutorizacaoService(Conta conta) {
        if (conta == null) {
            throw new IllegalArgumentException("A conta é obrigatória.");
        }

        this.conta = conta;
    }

    public Boolean autorizar(String senha) {
        return this.conta.getContaAcesso().autenticar(senha);
    }

    public Boolean contaBloqueada() {
        return this.conta.getContaAcesso().isBloqueado();
    }
}