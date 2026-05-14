package br.fiap.bank.atm.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Conta extends BaseEntity {

    protected Cliente cliente;
    protected Dinheiro saldo;
    protected Double taxa;
    protected StatusConta status;
    protected LocalDate dataAbertura;
    protected ContaAcesso contaAcesso;
    protected List<Movimentacao> movimentacoes;

    public Conta(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial, Double taxa) {
        super();

        if (cliente == null) {
            throw new IllegalArgumentException("O cliente é obrigatório.");
        }

        if (contaAcesso == null) {
            throw new IllegalArgumentException("A conta de acesso é obrigatória.");
        }

        if (saldoInicial == null) {
            throw new IllegalArgumentException("O saldo inicial é obrigatório.");
        }

        if (taxa == null) {
            throw new IllegalArgumentException("A taxa é obrigatória.");
        }

        this.cliente = cliente;
        this.contaAcesso = contaAcesso;
        this.saldo = saldoInicial;
        this.taxa = taxa;
        this.status = StatusConta.ATIVA;
        this.dataAbertura = LocalDate.now();
        this.movimentacoes = new ArrayList<Movimentacao>();
    }

    public void realizarDeposito(Dinheiro valor) {
        validarContaAtiva();
        validarValorPositivo(valor);

        this.saldo = this.saldo.somar(valor);
        registrarMovimentacao(TipoMovimentacao.DEPOSITO, valor);
    }

    public void realizarSaque(Dinheiro valor) {
        validarContaAtiva();
        validarValorPositivo(valor);

        Dinheiro valorTotalNecessario = valor.somar(obterTaxaParaSaque());
        validarSaldoDisponivel(valorTotalNecessario);

        this.saldo = this.saldo.subtrair(valor);
        registrarMovimentacao(TipoMovimentacao.SAQUE, valor);

        aplicarRegraDeTaxa();
    }

    protected abstract void aplicarRegraDeTaxa();

    protected Dinheiro obterTaxaParaSaque() {
        return Dinheiro.ZERO;
    }

    protected void registrarMovimentacao(TipoMovimentacao tipoMovimentacao, Dinheiro valor) {
        Movimentacao movimentacao = new Movimentacao(tipoMovimentacao, valor);
        this.movimentacoes.add(movimentacao);
    }

    protected void validarContaAtiva() {
        if (!StatusConta.ATIVA.equals(this.status)) {
            throw new IllegalStateException("A conta não está ativa.");
        }
    }

    protected void validarValorPositivo(Dinheiro valor) {
        if (valor == null || !Boolean.TRUE.equals(valor.ehPositivo())) {
            throw new IllegalArgumentException("O valor informado deve ser maior que zero.");
        }
    }

    protected void validarSaldoDisponivel(Dinheiro valor) {
        if (!Boolean.TRUE.equals(this.saldo.maiorOuIgual(valor))) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar a operação.");
        }
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Dinheiro getSaldo() {
        return saldo;
    }

    public StatusConta getStatus() {
        return status;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public ContaAcesso getContaAcesso() {
        return contaAcesso;
    }

    public List<Movimentacao> getMovimentacoes() {
        return Collections.unmodifiableList(movimentacoes);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}