package br.fiap.bank.atm.model;

public class ContaPoupanca extends Conta {
    private static final Double TAXA_SAQUE = Double.valueOf("0.00");

    public ContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial, TAXA_SAQUE);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        // Conta poupança não possui taxa de saque nesta versão.
    }

    public void aplicarRendimento(Dinheiro valorRendimento) {
        validarContaAtiva();
        validarValorPositivo(valorRendimento);

        this.saldo = this.saldo.somar(valorRendimento);
        registrarMovimentacao(TipoMovimentacao.RENDIMENTO, valorRendimento);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}