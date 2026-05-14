package br.fiap.bank.atm.application;

import br.fiap.bank.atm.infrastructure.ContaRepository;
import br.fiap.bank.atm.model.Conta;
import br.fiap.bank.atm.model.Dinheiro;
import br.fiap.bank.atm.model.Movimentacao;

import java.util.List;

public class ContaService {

    private Conta conta;
    private ContaRepository contaRepository;

    public ContaService(Conta conta) {
        this(conta, ContaRepository.getInstance());
    }

    public ContaService(Conta conta, ContaRepository contaRepository) {
        if (conta == null) {
            throw new IllegalArgumentException("A conta é obrigatória.");
        }

        if (contaRepository == null) {
            throw new IllegalArgumentException("O repositório de conta é obrigatório.");
        }

        this.conta = conta;
        this.contaRepository = contaRepository;
        this.contaRepository.salvar(conta);
    }

    public void realizarDeposito(Dinheiro valor) {
        this.conta.realizarDeposito(valor);
        this.contaRepository.salvar(this.conta);
    }

    public void realizarSaque(Dinheiro valor) {
        this.conta.realizarSaque(valor);
        this.contaRepository.salvar(this.conta);
    }

    public Dinheiro obterSaldo() {
        return this.conta.getSaldo();
    }

    public List<Movimentacao> obterMovimentacoes() {
        return this.conta.getMovimentacoes();
    }

    public Conta getConta() {
        return conta;
    }
}