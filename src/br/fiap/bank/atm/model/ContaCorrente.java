package br.fiap.bank.atm.model;

public class ContaCorrente extends Conta {

    private static final Double TAXA_SAQUE = Double.valueOf("2.50");

    public ContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial, TAXA_SAQUE);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        Dinheiro valorTaxa = Dinheiro.of(this.taxa);

        if (Boolean.TRUE.equals(valorTaxa.ehPositivo())) {
            this.saldo = this.saldo.subtrair(valorTaxa);
            registrarMovimentacao(TipoMovimentacao.TAXA, valorTaxa);
        }
    }

    @Override
    protected Dinheiro obterTaxaParaSaque() {
        return Dinheiro.of(this.taxa);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}