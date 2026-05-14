package br.fiap.bank.atm.model;

import java.time.LocalDateTime;

public class Movimentacao extends BaseEntity {

    private LocalDateTime dataHora;
    private TipoMovimentacao tipoMovimentacao;
    private Dinheiro valor;

    public Movimentacao(TipoMovimentacao tipoMovimentacao, Dinheiro valor) {
        super();

        if (tipoMovimentacao == null) {
            throw new IllegalArgumentException("O tipo da movimentação é obrigatório.");
        }

        if (valor == null) {
            throw new IllegalArgumentException("O valor da movimentação é obrigatório.");
        }

        this.dataHora = LocalDateTime.now();
        this.tipoMovimentacao = tipoMovimentacao;
        this.valor = valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public TipoMovimentacao getTipoMovimentacao() {
        return tipoMovimentacao;
    }

    public Dinheiro getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}